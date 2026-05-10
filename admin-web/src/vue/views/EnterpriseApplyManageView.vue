<script setup>
import { computed, onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

const loading = ref(false)
const rows = ref([])
const statusFilter = ref('')

async function load() {
  loading.value = true
  try {
    const { data } = await request.get('/admin/enterprise-apply/list')
    rows.value = data.data || []
  } finally {
    loading.value = false
  }
}

const filteredRows = computed(() => {
  if (statusFilter.value === '' || statusFilter.value == null) {
    return rows.value
  }
  const want = Number(statusFilter.value)
  return rows.value.filter((r) => Number(r.status) === want)
})

function statusLabel(s) {
  const n = Number(s)
  if (n === 0) return '待审核'
  if (n === 1) return '已通过'
  if (n === 2) return '已拒绝'
  return '—'
}

function statusTagType(s) {
  const n = Number(s)
  if (n === 0) return 'warning'
  if (n === 1) return 'success'
  if (n === 2) return 'danger'
  return 'info'
}

/** 格式化日期时间，将 ISO 格式的 T 替换为空格 */
function formatDateTime(dateTime) {
  if (!dateTime) return '—'
  const s = String(dateTime)
  return s.replace('T', ' ')
}

async function review(row, status) {
  const label = status === 1 ? '通过' : '拒绝'
  try {
    await ElMessageBox.confirm(`确定「${label}」用户「${row.realname || row.userNickname || row.userId}」的申请？`, '审核确认', {
      type: status === 1 ? 'success' : 'warning',
    })
  } catch {
    return
  }
  loading.value = true
  try {
    await request.post('/admin/enterprise-apply/review', { id: row.id, status })
    ElMessage.success(`已${label}`)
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
      <span class="title">企业员工申请审核</span>
      <div class="filters">
        <el-select v-model="statusFilter" placeholder="全部状态" clearable style="width: 140px">
          <el-option label="全部" value="" />
          <el-option label="待审核" value="0" />
          <el-option label="已通过" value="1" />
          <el-option label="已拒绝" value="2" />
        </el-select>
        <el-button @click="load">刷新</el-button>
      </div>
    </div>

    <el-table :data="filteredRows" stripe border>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column prop="userId" label="用户ID" width="90" />
      <el-table-column prop="userNickname" label="用户昵称" min-width="110" show-overflow-tooltip />
      <el-table-column prop="enterpriseName" label="企业" min-width="140" show-overflow-tooltip />
      <el-table-column prop="realname" label="姓名" width="100" />
      <el-table-column prop="mobile" label="手机" width="120" />
      <el-table-column prop="position" label="部门/岗位" min-width="140" show-overflow-tooltip />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusTagType(row.status)" size="small">{{ statusLabel(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" width="170">
        <template #default="{ row }">
          {{ formatDateTime(row.updateTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <template v-if="Number(row.status) === 0">
            <el-button type="success" link @click="review(row, 1)">通过</el-button>
            <el-button type="danger" link @click="review(row, 2)">拒绝</el-button>
          </template>
          <span v-else class="muted">—</span>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  flex-wrap: wrap;
  gap: 12px;
}
.title {
  font-size: 16px;
  font-weight: 600;
}
.filters {
  display: flex;
  align-items: center;
  gap: 10px;
}
.muted {
  color: #c0c4cc;
  font-size: 13px;
}
</style>
