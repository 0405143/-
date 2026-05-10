<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

// 后端基础地址
const BASE_URL = 'http://localhost:8080'
const uploadAction = BASE_URL + '/api/common/upload'
const uploadHeaders = computed(() => {
  const token = localStorage.getItem('admin_token')
  return token ? { Token: token } : {}
})

function onBannerImageSuccess(res) {
  const code = Number(res?.code)
  if (code !== 1 && code !== 200) {
    ElMessage.error(res?.msg || '上传失败')
    return
  }
  const rel = res?.data?.url
  if (rel) {
    form.image = String(rel).trim()
    ElMessage.success('图片已上传')
    return
  }
  ElMessage.error('响应缺少文件路径')
}

function beforeBannerImageUpload(file) {
  const ok = file.type?.startsWith('image/')
  if (!ok) {
    ElMessage.warning('请选择图片文件')
  }
  return ok
}

const loading = ref(false)
const rows = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null,
  image: '',
  bookId: 0,
  sort: 0,
  status: 1,
})

async function load() {
  loading.value = true
  try {
    const { data } = await request.get('/admin/banner/list')
    rows.value = data.data || []
  } finally {
    loading.value = false
  }
}

function openAdd() {
  isEdit.value = false
  form.id = null
  form.image = ''
  form.bookId = 0
  form.sort = 0
  form.status = 1
  dialogVisible.value = true
}

function openEdit(row) {
  isEdit.value = true
  form.id = row.id
  form.image = row.image || ''
  form.bookId = row.bookId ?? 0
  form.sort = row.sort ?? 0
  form.status = row.status ?? 1
  dialogVisible.value = true
}

async function save() {
  loading.value = true
  try {
    const body = { image: form.image, bookId: form.bookId, sort: form.sort, status: form.status }
    if (isEdit.value) {
      body.id = form.id
      await request.put('/admin/banner', body)
    } else {
      await request.post('/admin/banner', body)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await load()
  } finally {
    loading.value = false
  }
}

async function remove(row) {
  try {
    await ElMessageBox.confirm('删除该轮播？', '确认', { type: 'warning' })
  } catch {
    return
  }
  await request.delete(`/admin/banner/${row.id}`)
  ElMessage.success('已删除')
  await load()
}

function resolveImageUrl(path) {
  const s = String(path || '').trim()
  if (!s) return ''
  if (/^https?:\/\//i.test(s) || s.startsWith('//') || s.startsWith('data:')) return s
  if (s.startsWith('/')) return `${BASE_URL}${s}`
  return s
}

function previewListFor(row) {
  const u = resolveImageUrl(row?.image)
  return u ? [u] : []
}

onMounted(load)
</script>

<template>
  <div v-loading="loading">
    <div class="toolbar">
      <span class="title">首页轮播（对应小程序 reading/banners）</span>
      <el-button type="primary" @click="openAdd">新增</el-button>
    </div>
    <el-table :data="rows" stripe border>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column label="图片" min-width="240">
        <template #default="{ row }">
          <el-image
            v-if="row.image"
            class="banner-table-img"
            :src="resolveImageUrl(row.image)"
            :preview-src-list="previewListFor(row)"
            fit="contain"
            preview-teleported
            hide-on-click-modal
          />
          <span v-else class="muted">未设置</span>
        </template>
      </el-table-column>

      <el-table-column prop="bookId" label="关联书籍 ID" width="120" />
      <el-table-column prop="sort" label="排序" width="80" />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          {{ row.status === 1 ? '启用' : '禁用' }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="140" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="openEdit(row)">编辑</el-button>
          <el-button type="danger" link @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑轮播' : '新增轮播'" width="560px">
      <el-form label-width="110px">
        <el-form-item label="轮播图片">
          <div class="img-row">
            <el-upload
              :action="uploadAction"
              name="file"
              :headers="uploadHeaders"
              :show-file-list="false"
              accept="image/*"
              :before-upload="beforeBannerImageUpload"
              :on-success="onBannerImageSuccess"
            >
              <el-button type="primary">本地上传</el-button>
            </el-upload>
            <span class="img-tip">字段 file；保存为相对路径（如 /uploads/xxx.png），小程序会拼站点域名</span>
          </div>
          <el-input v-model="form.image" placeholder="上传后自动填入，也可手动填写图片地址" class="mt" />
          <div v-if="form.image" class="img-preview">
            <span class="preview-label">预览（可点击放大）</span>
            <el-image
              class="banner-dialog-preview"
              :src="resolveImageUrl(form.image)"
              :preview-src-list="[resolveImageUrl(form.image)]"
              fit="contain"
              preview-teleported
              hide-on-click-modal
            />
          </div>
        </el-form-item>
        <el-form-item label="关联书籍 ID">
          <el-input-number v-model="form.bookId" :min="0" class="w-full" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sort" class="w-full" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" class="w-full">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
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
.w-full {
  width: 100%;
}
.banner-table-img {
  width: 200px;
  height: 112px;
  border-radius: 6px;
  border: 1px solid var(--el-border-color);
  background: var(--el-fill-color-light);
}
.banner-table-img :deep(.el-image__inner) {
  cursor: zoom-in;
}
.muted {
  color: var(--el-text-color-placeholder);
  font-size: 13px;
}
.img-row {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px;
}
.img-tip {
  font-size: 12px;
  color: var(--el-text-color-secondary);
  line-height: 1.4;
  flex: 1;
  min-width: 180px;
}
.mt {
  margin-top: 10px;
}
.img-preview {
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
.banner-dialog-preview {
  max-width: 100%;
  max-height: 200px;
  border: 1px solid var(--el-border-color);
  border-radius: 4px;
}
.banner-dialog-preview :deep(.el-image__inner) {
  max-height: 200px;
  object-fit: contain;
  cursor: zoom-in;
}
</style>
