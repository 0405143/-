<script setup>
import { onMounted, reactive, ref, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'
import CategoryTree from '../components/CategoryTree.vue'

const loading = ref(false)
const treeData = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null,
  name: '',
  sort: 0,
  status: 1,
  pid: 0,
})

const currentParentCategory = ref(null)

async function load() {
  loading.value = true
  try {
    // 加载树状结构的分类数据
    const { data: categoriesData } = await request.get('/admin/category/tree')
    treeData.value = categoriesData.data || []
  } finally {
    loading.value = false
  }
}

function openAdd() {
  isEdit.value = false
  form.id = null
  form.name = ''
  form.sort = 0
  form.status = 1
  form.pid = 0
  dialogVisible.value = true
}

function handleAddSubcategory(parentData) {
  isEdit.value = false
  form.id = null
  form.name = ''
  form.sort = 0
  form.status = 1
  form.pid = parentData.id
  currentParentCategory.value = parentData
  dialogVisible.value = true
}

async function openEdit(row) {
  loading.value = true
  try {
    const { data } = await request.get(`/admin/category/${row.id}`)
    const c = data.data
    isEdit.value = true
    form.id = c.id
    form.name = c.name || ''
    form.sort = c.sort ?? 0
    form.status = c.status ?? 1
    form.pid = c.pid ?? 0
    dialogVisible.value = true
  } finally {
    loading.value = false
  }
}

function handleEditCategory(data) {
  openEdit(data)
}

async function handleDeleteCategory(data) {
  try {
    await ElMessageBox.confirm(`删除分类「${data.name}」？`, '确认', { type: 'warning' })
  } catch {
    return
  }
  await request.delete(`/admin/category/${data.id}`)
  ElMessage.success('已删除')
  await load()
}

async function save() {
  if (!String(form.name || '').trim()) {
    ElMessage.warning('请填写分类名称')
    return
  }
  loading.value = true
  try {
    const body = { name: form.name, sort: form.sort, status: form.status, pid: form.pid }
    if (isEdit.value) {
      body.id = form.id
      await request.put('/admin/category', body)
    } else {
      await request.post('/admin/category', body)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await load()
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <div v-loading="loading">
    <div class="toolbar">
      <span class="title">图书分类（小程序 reading/categories）</span>
      <el-button type="primary" @click="openAdd">新增顶级分类</el-button>
    </div>
    
    <div class="category-tree-section">
      <h4>分类树结构</h4>
      <CategoryTree
        :tree-data="treeData"
        @edit="handleEditCategory"
        @add="handleAddSubcategory"
        @delete="handleDeleteCategory"
      />
    </div>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑分类' : (form.pid === 0 ? '新增顶级分类' : `新增子分类 - ${currentParentCategory?.name || ''}`)" width="520px">
      <el-form label-width="90px">
        <el-form-item label="名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sort" class="w" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" class="w">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item v-if="form.pid !== 0" label="父分类">
          <el-input :value="currentParentCategory?.name || ''" disabled />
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
.w {
  width: 100%;
}

.category-tree-section {
  background: #f5f7fa;
  padding: 16px;
  border-radius: 8px;
  margin-bottom: 20px;
}

.category-tree-section h4 {
  margin-top: 0;
  margin-bottom: 16px;
  color: #303133;
  font-size: 14px;
  font-weight: 600;
}
</style>
