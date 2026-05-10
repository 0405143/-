<script setup>
import { onMounted, reactive, ref, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

const loading = ref(false)
const rows = ref([])
const dialogVisible = ref(false)
const bookBindDialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null,
  name: '',
  description: '',
  status: 1,
})

const bookBindForm = reactive({
  enterpriseId: null,
  selectedBooks: [],
})

const books = ref([])
const booksLoading = ref(false)

async function load() {
  loading.value = true
  try {
    const { data } = await request.get('/admin/enterprise/list')
    rows.value = data.data || []
  } finally {
    loading.value = false
  }
}

function openAdd() {
  isEdit.value = false
  form.id = null
  form.name = ''
  form.description = ''
  form.status = 1
  dialogVisible.value = true
}

async function openEdit(row) {
  loading.value = true
  try {
    const { data } = await request.get(`/admin/enterprise/${row.id}`)
    const e = data.data
    isEdit.value = true
    form.id = e.id
    form.name = e.name || ''
    form.description = e.description || ''
    form.status = e.status ?? 1
    dialogVisible.value = true
  } finally {
    loading.value = false
  }
}

async function save() {
  if (!String(form.name || '').trim()) {
    ElMessage.warning('请填写企业名称')
    return
  }
  loading.value = true
  try {
    const body = { name: form.name, description: form.description, status: form.status }
    if (isEdit.value) {
      body.id = form.id
      await request.put('/admin/enterprise', body)
    } else {
      await request.post('/admin/enterprise', body)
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
    await ElMessageBox.confirm(`删除企业「${row.name}」？`, '确认', { type: 'warning' })
  } catch {
    return
  }
  await request.delete(`/admin/enterprise/${row.id}`)
  ElMessage.success('已删除')
  await load()
}

async function loadBooks() {
  booksLoading.value = true
  try {
    const { data } = await request.get('/admin/book/list')
    books.value = data.data?.list || []
  } finally {
    booksLoading.value = false
  }
}

async function openBookBindDialog(row) {
  bookBindForm.enterpriseId = row.id
  bookBindForm.selectedBooks = []
  
  // Load all books
  await loadBooks()
  
  // Load currently bound books for this enterprise
  try {
    const { data } = await request.get(`/admin/enterprise/${row.id}/books`)
    const boundBooks = data.data || []
    bookBindForm.selectedBooks = boundBooks.map(book => book.id)
  } catch {
    // Ignore error if endpoint doesn't exist yet
  }
  
  bookBindDialogVisible.value = true
}

async function saveBookBindings() {
  if (!bookBindForm.enterpriseId) {
    ElMessage.warning('请选择企业')
    return
  }
  
  loading.value = true
  try {
    await request.post(`/admin/enterprise/${bookBindForm.enterpriseId}/books`, {
      bookIds: bookBindForm.selectedBooks
    })
    ElMessage.success('书籍绑定成功')
    bookBindDialogVisible.value = false
  } finally {
    loading.value = false
  }
}

function statusText(s) {
  const n = Number(s)
  if (n === 1) return '启用'
  if (n === 0) return '停用'
  return String(s ?? '—')
}

onMounted(load)
</script>

<template>
  <div v-loading="loading">
    <div class="toolbar">
      <span class="title">企业管理（小程序企业员工认证可选企业）</span>
      <el-button type="primary" @click="openAdd">新增企业</el-button>
    </div>
    <el-table :data="rows" stripe border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="企业名称" min-width="160" />
      <el-table-column prop="description" label="简介" min-width="200" show-overflow-tooltip />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          {{ statusText(row.status) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="220" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="openEdit(row)">编辑</el-button>
          <el-button type="success" link @click="openBookBindDialog(row)">绑定书籍</el-button>
          <el-button type="danger" link @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑企业' : '新增企业'" width="520px">
      <el-form label-width="90px">
        <el-form-item label="名称">
          <el-input v-model="form.name" placeholder="与小程序填写一致便于匹配" />
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :value="1">启用</el-radio>
            <el-radio :value="0">停用</el-radio>
          </el-radio-group>
          <div class="hint">停用后不在小程序企业列表中展示</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="loading" @click="save">保存</el-button>
      </template>
    </el-dialog>

    <!-- 绑定书籍对话框 -->
    <el-dialog v-model="bookBindDialogVisible" title="绑定书籍" width="640px">
      <div v-loading="booksLoading">
        <el-form label-width="90px">
          <el-form-item label="可绑定书籍">
            <el-select
              v-model="bookBindForm.selectedBooks"
              multiple
              filterable
              allow-create
              default-first-option
              placeholder="请选择书籍"
              style="width: 100%"
            >
              <el-option
                v-for="book in books"
                :key="book.id"
                :label="`${book.displayTitle || book.title}（#${book.id}）`"
                :value="book.id"
              />
            </el-select>
            <div class="hint">选择企业员工可免费阅读的书籍</div>
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="bookBindDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="loading" @click="saveBookBindings">保存绑定</el-button>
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
.hint {
  font-size: 12px;
  color: #909399;
  margin-top: 6px;
}
</style>
