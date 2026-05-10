<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

// 后端基础地址
const BASE_URL = 'http://localhost:8080'

/** 与 vite proxy `/api` → 后端一致；若部署在子路径可改为 `${import.meta.env.BASE_URL}api/common/upload` */
const uploadAction = BASE_URL + '/api/common/upload'
const uploadHeaders = computed(() => {
  const token = localStorage.getItem('admin_token')
  return token ? { Token: token } : {}
})

function resolveImageUrl(path) {
  const s = String(path || '').trim()
  if (!s) return ''
  if (/^https?:\/\//i.test(s) || s.startsWith('//') || s.startsWith('data:')) return s
  if (s.startsWith('/')) return `${BASE_URL}${s}`
  return `${BASE_URL}/uploads/${s}`
}

function previewListFor(cover) {
  const u = resolveImageUrl(cover)
  return u ? [u] : []
}

function onCoverUploadSuccess(res) {
  const code = Number(res?.code)
  if (code !== 1 && code !== 200) {
    ElMessage.error(res?.msg || '上传失败')
    return
  }
  const rel = res?.data?.url
  if (rel) {
    form.cover = String(rel).trim()
    ElMessage.success('封面已上传')
    return
  }
  ElMessage.error('响应缺少文件路径')
}

function beforeCoverUpload(file) {
  const ok = file.type?.startsWith('image/')
  if (!ok) {
    ElMessage.warning('请选择图片文件')
  }
  return ok
}

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const isEdit = ref(false)

const form = reactive({
  id: null,
  categoryId: null,
  categoryPath: [], // 分类路径，用于级联选择
  title: '',
  displayTitle: '',
  intro: '',
  displayIntro: '',
  cover: '',
  price: 0,
  readCount: 0,
  author: '',
  totalPages: 0,
  maxReadablePage: 0,
  canReadFull: false,
  status: 1,
})

const categoryTree = ref([])
const parentCategories = ref([])
const subCategories = ref([])

async function fetchCategories() {
  try {
    const { data } = await request.get('/admin/category/tree')
    const treeData = data.data || []
    
    // 构建用于级联选择的分类树结构
    const buildCascadeTree = (nodes) => {
      return nodes.map(node => {
        const cascaderNode = {
          value: node.id,
          label: `${node.name}（#${node.id}）`,
          children: node.children ? buildCascadeTree(node.children) : []
        }
        return cascaderNode
      })
    }
    
    const cascadeTree = buildCascadeTree(treeData)
    categoryTree.value = cascadeTree
    parentCategories.value = treeData // 保留原始树结构，用于其他操作
    subCategories.value = []
  } catch {
    categoryTree.value = []
    parentCategories.value = []
    subCategories.value = []
  }
}

async function fetchList() {
  loading.value = true
  try {
    const { data } = await request.get('/admin/book/list', {
      params: { page: page.value, pageSize: pageSize.value },
    })
    const p = data.data
    tableData.value = p?.list ?? []
    total.value = Number(p?.total ?? 0)
  } finally {
    loading.value = false
  }
}

function onPageChange() {
  fetchList()
}

function onSizeChange() {
  page.value = 1
  fetchList()
}

function updateSubCategories(parentId) {
  form.parentCategoryId = parentId
  // 不要重置 form.categoryId，保持用户的选择
  subCategories.value = []
  
  if (parentId) {
    const parent = categoryTree.value.find(cat => cat.id === parentId)
    if (parent && parent.children) {
      subCategories.value = parent.children
    }
  }
}

function resetForm() {
  form.id = null
  form.categoryId = null
  form.categoryPath = []
  form.title = ''
  form.displayTitle = ''
  form.intro = ''
  form.displayIntro = ''
  form.cover = ''
  form.price = 0
  form.readCount = 0
  form.author = ''
  form.totalPages = 0
  form.maxReadablePage = 0
  form.canReadFull = false
  form.status = 1
  subCategories.value = []
}

function openAdd() {
  isEdit.value = false
  resetForm()
  dialogVisible.value = true
}

async function openEdit(row) {
  loading.value = true
  try {
    const { data } = await request.get(`/admin/book/${row.id}`)
    const b = data.data
    isEdit.value = true
    
    // Set basic form fields
    form.id = b.id
    form.categoryId = b.categoryId ?? null
    form.title = b.title ?? ''
    form.displayTitle = b.displayTitle ?? ''
    form.intro = b.intro ?? ''
    form.displayIntro = b.displayIntro ?? ''
    form.cover = b.cover ?? ''
    form.price = Number(b.price ?? 0)
    form.readCount = b.readCount ?? 0
    form.author = b.author ?? ''
    form.totalPages = b.totalPages ?? 0
    form.maxReadablePage = b.maxReadablePage ?? 0
    form.canReadFull = !!b.canReadFull
    form.status = b.status ?? 1
    
    // 构建分类路径
    if (form.categoryId) {
      form.categoryPath = buildCategoryPath(parentCategories.value, form.categoryId)
    } else {
      form.categoryPath = []
    }
    
    dialogVisible.value = true
  } finally {
    loading.value = false
  }
}

// 构建分类路径
function buildCategoryPath(categories, targetId) {
  const path = []
  
  function findPath(nodes, id) {
    for (const node of nodes) {
      if (node.id === id) {
        path.unshift(node.id)
        return true
      }
      if (node.children && node.children.length > 0) {
        if (findPath(node.children, id)) {
          path.unshift(node.id)
          return true
        }
      }
    }
    return false
  }
  
  findPath(categories, targetId)
  return path
}

async function save() {
  // Determine the actual categoryId
  let actualCategoryId = form.categoryPath.length > 0 ? form.categoryPath[form.categoryPath.length - 1] : null
  
  if (!actualCategoryId) {
    ElMessage.warning('请选择分类')
    return
  }
  if (!String(form.title || '').trim()) {
    ElMessage.warning('请填写书名')
    return
  }
  loading.value = true
  try {
    const body = { ...form, categoryId: actualCategoryId }
    if (isEdit.value) {
      await request.put('/admin/book', body)
    } else {
      const { data } = await request.post('/admin/book', { ...body, id: undefined })
      if (data.data?.id) {
        form.id = data.data.id
      }
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await fetchList()
  } finally {
    loading.value = false
  }
}

async function remove(row) {
  try {
    await ElMessageBox.confirm(`确定删除图书「${row.displayTitle || row.title}」？删除后不可恢复（若有订单等关联将失败）。`, '确认删除', {
      type: 'warning',
    })
  } catch {
    return
  }
  loading.value = true
  try {
    await request.delete(`/admin/book/${row.id}`)
    ElMessage.success('已删除')
    await fetchList()
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  await fetchCategories()
  await fetchList()
})
</script>

<template>
  <div v-loading="loading">
    <div class="toolbar">
      <span class="title">图书管理（小程序书库/阅读数据源）</span>
      <el-button type="primary" :disabled="!parentCategories.length" @click="openAdd">新增图书</el-button>
    </div>
    <el-alert
      v-if="!parentCategories.length"
      type="warning"
      :closable="false"
      show-icon
      title="请先在「图书分类」中至少新增一个分类，再添加图书。"
      class="mb"
    />
    <el-table :data="tableData" stripe border>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="displayTitle" label="展示书名" min-width="140" show-overflow-tooltip />
      <el-table-column prop="categoryId" label="分类 ID" width="90" />
      <el-table-column prop="price" label="价格" width="90" />
      <el-table-column prop="status" label="状态" width="88">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
            {{ row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="140" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="openEdit(row)">编辑</el-button>
          <el-button type="danger" link @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="pager">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="pageSize"
        :total="total"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next"
        background
        @current-change="onPageChange"
        @size-change="onSizeChange"
      />
    </div>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑图书' : '新增图书'" width="640px" destroy-on-close>
      <el-form label-width="120px" class="book-form">
        <el-form-item label="分类" required>
          <el-cascader
            v-model="form.categoryPath"
            :options="categoryTree"
            placeholder="请选择分类"
            label-width="120px"
            :filterable="true"
            :props="{
              expandTrigger: 'hover',
              checkStrictly: false,
              emitPath: true
            }"
          />
          <div class="hint">可以选择任意层级的分类</div>
        </el-form-item>
        <el-form-item label="书名 title" required>
          <el-input v-model="form.title" placeholder="内部/搜索用书名" />
        </el-form-item>
        <el-form-item label="展示标题">
          <el-input v-model="form.displayTitle" placeholder="留空则与书名一致" />
        </el-form-item>
        <el-form-item label="简介 intro">
          <el-input v-model="form.intro" type="textarea" :rows="2" />
        </el-form-item>
        <el-form-item label="展示简介">
          <el-input v-model="form.displayIntro" type="textarea" :rows="2" placeholder="留空则与简介一致" />
        </el-form-item>
        <el-form-item label="封面">
          <div class="cover-row">
            <el-upload
              class="cover-upload"
              :action="uploadAction"
              name="file"
              :headers="uploadHeaders"
              :show-file-list="false"
              accept="image/*"
              :before-upload="beforeCoverUpload"
              :on-success="onCoverUploadSuccess"
            >
              <el-button type="primary">本地上传</el-button>
            </el-upload>
            <span class="cover-tip">multipart 字段 file；入库为相对路径（如 /uploads/xxx.jpg），小程序会拼站点域名加载</span>
          </div>
          <el-input v-model="form.cover" placeholder="上传后自动填入，也可手动粘贴图片地址" class="mt" />
          <div v-if="form.cover" class="cover-preview">
            <span class="preview-label">预览（可点击放大）</span>
            <el-image
              class="book-cover-preview"
              :src="resolveImageUrl(form.cover)"
              :preview-src-list="previewListFor(form.cover)"
              fit="contain"
              preview-teleported
              hide-on-click-modal
            />
          </div>
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="form.price" :min="0" :step="0.01" class="w" />
        </el-form-item>
        <el-form-item label="阅读量">
          <el-input-number v-model="form.readCount" :min="0" class="w" />
        </el-form-item>
        <el-form-item label="作者">
          <el-input v-model="form.author" />
        </el-form-item>
        <el-form-item label="总页数">
          <el-input-number v-model="form.totalPages" :min="0" class="w" />
        </el-form-item>
        <el-form-item label="试读上限页">
          <el-input-number v-model="form.maxReadablePage" :min="0" class="w" />
        </el-form-item>
        <el-form-item label="全员可读全书">
          <el-switch v-model="form.canReadFull" />
        </el-form-item>
        <el-form-item label="上架">
          <el-radio-group v-model="form.status">
            <el-radio :value="1">上架</el-radio>
            <el-radio :value="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="loading" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}
.title {
  font-size: 16px;
  font-weight: 600;
}
.mb {
  margin-bottom: 12px;
}
.pager {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}
.book-form .w {
  width: 100%;
}
.cover-row {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px;
}
.cover-tip {
  font-size: 12px;
  color: var(--el-text-color-secondary);
  line-height: 1.4;
  flex: 1;
  min-width: 200px;
}
.mt {
  margin-top: 10px;
}
.cover-preview {
  margin-top: 10px;
  display: flex;
  align-items: flex-start;
  gap: 10px;
}
.preview-label {
  font-size: 13px;
  color: var(--el-text-color-regular);
  padding-top: 4px;
}
.book-cover-preview {
  max-width: 200px;
  max-height: 280px;
  border: 1px solid var(--el-border-color);
  border-radius: 4px;
  background: var(--el-fill-color-light);
}

.book-cover-preview :deep(.el-image__inner) {
  max-height: 280px;
  object-fit: contain;
  cursor: zoom-in;
}

.hint {
  font-size: 12px;
  color: #999;
  margin-top: 6px;
  line-height: 1.4;
}
</style>
