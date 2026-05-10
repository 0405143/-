<script setup>
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

/** 用户 status：库表约定 1 正常 0 禁用 */
function formatUserStatus(status) {
  if (status === 1 || status === '1') return '正常'
  if (status === 0 || status === '0') return '禁用'
  if (status == null || status === '') return '—'
  return String(status)
}

/** VIP 到期：vip_expire_time 为 Unix 秒，0 表示未开通 */
function formatVipExpire(vipExpireTime) {
  const sec = Number(vipExpireTime)
  if (!Number.isFinite(sec) || sec <= 0) return '未开通'
  const d = new Date(sec * 1000)
  const y = d.getFullYear()
  const m = d.getMonth() + 1
  const day = d.getDate()
  return `${y}年${m}月${day}日`
}

/** 格式化日期时间，将 ISO 格式的 T 替换为空格 */
function formatDateTime(dateTime) {
  if (!dateTime) return '—'
  const s = String(dateTime)
  return s.replace('T', ' ')
}

const loading = ref(false)
const tableData = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(10)

async function fetchList() {
  loading.value = true
  try {
    const { data: body } = await request.get('/user/list', {
      params: {
        page: page.value,
        pageSize: pageSize.value,
      },
    })
    const payload = body.data
    tableData.value = payload?.list ?? []
    total.value = Number(payload?.total ?? 0)
  } finally {
    loading.value = false
  }
}

function onPageChange(p) {
  page.value = p
  fetchList()
}

function onSizeChange(s) {
  pageSize.value = s
  page.value = 1
  fetchList()
}

async function onDelete(row) {
  try {
    await ElMessageBox.confirm(`确定删除用户「${row.nickname || row.loginAccount || row.id}」？`, '删除确认', {
      type: 'warning',
      confirmButtonText: '删除',
      cancelButtonText: '取消',
    })
  } catch {
    return
  }
  loading.value = true
  try {
    await request.delete(`/user/${row.id}`)
    ElMessage.success('删除成功')
    await fetchList()
  } finally {
    loading.value = false
  }
}

onMounted(fetchList)
</script>

<template>
  <div class="user-page">
    <h2 class="page-title">用户管理</h2>
    <el-card class="mt user-card" shadow="never" v-loading="loading">
      <el-table :data="tableData" stripe class="user-table" empty-text="暂无数据">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="loginAccount" label="登录名" min-width="120" show-overflow-tooltip />
        <el-table-column prop="nickname" label="昵称" min-width="120" show-overflow-tooltip />
        <el-table-column prop="lang" label="语言" width="80" />
        <el-table-column label="状态" width="90">
          <template #default="{ row }">
            {{ formatUserStatus(row.status) }}
          </template>
        </el-table-column>
        <el-table-column label="VIP 过期" min-width="160">
          <template #default="{ row }">
            {{ formatVipExpire(row.vipExpireTime) }}
          </template>
        </el-table-column>
        <el-table-column label="创建时间" min-width="170">
          <template #default="{ row }">
            {{ formatDateTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right">
          <template #default="{ row }">
            <el-button type="danger" link @click="onDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pager">
        <el-pagination
          v-model:current-page="page"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          background
          @current-change="onPageChange"
          @size-change="onSizeChange"
        />
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.user-page {
  width: 100%;
  max-width: none;
  box-sizing: border-box;
}
.page-title {
  margin: 0 0 12px;
  font-size: 18px;
  font-weight: 600;
}
.mt {
  margin-top: 20px;
}
.user-card {
  width: 100%;
}
.user-card :deep(.el-card__body) {
  width: 100%;
  box-sizing: border-box;
}
.user-table {
  width: 100%;
}
.pager {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}
</style>
