<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

const loading = ref(false)
const rows = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null,
  name: '',
  price: 0,
  days: 0,
  sort: 0,
  status: 1,
})

async function load() {
  loading.value = true
  try {
    const { data } = await request.get('/admin/vip/list')
    rows.value = data.data || []
  } finally {
    loading.value = false
  }
}

function openAdd() {
  isEdit.value = false
  form.id = null
  form.name = ''
  form.price = 0
  form.days = 0
  form.sort = 0
  form.status = 1
  dialogVisible.value = true
}

async function openEdit(row) {
  loading.value = true
  try {
    const { data } = await request.get(`/admin/vip/${row.id}`)
    const p = data.data
    isEdit.value = true
    form.id = p.id
    form.name = p.name || ''
    form.price = Number(p.price ?? 0)
    form.days = p.days ?? 0
    form.sort = p.sort ?? 0
    form.status = p.status ?? 1
    dialogVisible.value = true
  } finally {
    loading.value = false
  }
}

async function save() {
  if (!String(form.name || '').trim()) {
    ElMessage.warning('请填写套餐名称')
    return
  }
  loading.value = true
  try {
    const body = {
      name: form.name,
      price: form.price,
      days: form.days,
      months: 0,
      sort: form.sort,
      status: form.status,
    }
    if (isEdit.value) {
      body.id = form.id
      await request.put('/admin/vip', body)
    } else {
      await request.post('/admin/vip', body)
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
    await ElMessageBox.confirm(`删除套餐「${row.name}」？`, '确认', { type: 'warning' })
  } catch {
    return
  }
  await request.delete(`/admin/vip/${row.id}`)
  ElMessage.success('已删除')
  await load()
}

onMounted(load)
</script>

<template>
  <div v-loading="loading">
    <div class="toolbar">
      <span class="title">VIP 套餐（小程序 vip/packages）</span>
      <el-button type="primary" @click="openAdd">新增</el-button>
    </div>
    <el-table :data="rows" stripe border>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="name" label="名称" min-width="140" />
      <el-table-column prop="price" label="价格" width="90" />
      <el-table-column prop="days" label="天数" width="100" />
      <el-table-column prop="sort" label="排序" width="70" />
      <el-table-column label="状态" width="70">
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

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑套餐' : '新增套餐'" width="520px">
      <el-form label-width="90px">
        <el-form-item label="名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="form.price" :min="0" :step="0.01" class="w" />
        </el-form-item>
        <el-form-item label="有效天数">
          <el-input-number v-model="form.days" :min="0" class="w" />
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
</style>
