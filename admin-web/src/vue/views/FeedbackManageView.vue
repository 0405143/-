<script setup>

import { computed, onMounted, ref } from 'vue'

import { ElMessageBox } from 'element-plus'

import request from '../../utils/request.js'



const loading = ref(false)

const rows = ref([])

const total = ref(0)

const page = ref(1)

const pageSize = ref(10)



const detailVisible = ref(false)

const detailRow = ref(null)



// 后端基础地址
const BASE_URL = 'http://localhost:8080'

function resolveImageUrl(path) {

  const s = String(path || '').trim()

  if (!s) return ''

  // If it's already a full URL, check if it's a temporary miniprogram URL
  if (/^https?:\/\//i.test(s) || s.startsWith('//')) {
    // Check if it's a temporary miniprogram URL (http://tmp/...)
    const tmpMatch = s.match(/http:\/\/tmp\/(.*?)(?:$|\?)/)
    if (tmpMatch && tmpMatch[1]) {
      // Extract the filename from the temporary URL and use the uploads directory
      return `${BASE_URL}/uploads/${tmpMatch[1]}`
    }
    // Otherwise return the full URL as-is
    return s
  }

  // If it's a data URL, return it as-is
  if (s.startsWith('data:')) return s

  // If it's a relative path, add BASE_URL
  if (s.startsWith('/')) return `${BASE_URL}${s}`

  // If it's just a filename or path without leading slash, add BASE_URL and uploads prefix
  return `${BASE_URL}/uploads/${s}`

}



/** 小程序提交为逗号分隔 URL */

function parseFeedbackImages(imagesField) {

  if (imagesField == null || imagesField === '') return []

  if (Array.isArray(imagesField)) {

    return imagesField.map((x) => resolveImageUrl(x)).filter(Boolean)

  }

  const s = String(imagesField)

  try {

    const parsed = JSON.parse(s)

    if (Array.isArray(parsed)) {

      return parsed.map((x) => resolveImageUrl(x)).filter(Boolean)

    }

  } catch {

    // 非 JSON，按逗号分隔

  }

  return s

    .split(/[,，;；\s]+/)

    .map((x) => x.trim())

    .filter(Boolean)

    .map((x) => resolveImageUrl(x))

}



const detailImageList = computed(() => {

  if (!detailRow.value) return []

  return parseFeedbackImages(detailRow.value.images)

})



function imageCount(row) {

  return parseFeedbackImages(row?.images).length

}

/** 格式化日期时间，将 ISO 格式的 T 替换为空格 */
function formatDateTime(dateTime) {

  if (!dateTime) return '—'

  const s = String(dateTime)

  return s.replace('T', ' ')

}



async function load() {

  loading.value = true

  try {

    const { data } = await request.get('/admin/feedback/list', {

      params: { page: page.value, pageSize: pageSize.value },

    })

    const p = data.data

    rows.value = p?.list ?? []

    total.value = Number(p?.total ?? 0)

  } finally {

    loading.value = false

  }

}



function onSizeChange() {

  page.value = 1

  load()

}



function openDetail(row) {

  detailRow.value = row

  detailVisible.value = true

}



function onDetailClosed() {

  detailRow.value = null

}



async function remove(row) {

  try {

    await ElMessageBox.confirm('删除该反馈记录？', '确认', { type: 'warning' })

  } catch {

    return

  }

  await request.delete(`/admin/feedback/${row.id}`)

  await load()

}



onMounted(load)

</script>



<template>

  <div v-loading="loading">

    <div class="toolbar">

      <span class="title">意见反馈（小程序 feedback）</span>

    </div>

    <el-table :data="rows" stripe border>

      <el-table-column prop="id" label="ID" width="80" />

      <el-table-column prop="userId" label="用户 ID" width="100" />

      <el-table-column prop="content" label="内容摘要" min-width="200" show-overflow-tooltip />

      <el-table-column label="附图" width="90" align="center">

        <template #default="{ row }">

          {{ imageCount(row) ? `${imageCount(row)} 张` : '—' }}

        </template>

      </el-table-column>

      <el-table-column label="时间" width="170">
        <template #default="{ row }">
          {{ formatDateTime(row.createTime) }}
        </template>
      </el-table-column>

      <el-table-column label="操作" width="150" fixed="right">

        <template #default="{ row }">

          <el-button type="primary" link @click="openDetail(row)">详情</el-button>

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

        @current-change="load"

        @size-change="onSizeChange"

      />

    </div>



    <el-dialog

      v-model="detailVisible"

      title="反馈详情"

      width="640px"

      destroy-on-close

      @closed="onDetailClosed"

    >

      <template v-if="detailRow">

        <div class="detail-meta">

          <span>ID：{{ detailRow.id }}</span>

          <span>用户 ID：{{ detailRow.userId ?? '—' }}</span>

          <span>时间：{{ formatDateTime(detailRow.createTime) }}</span>

        </div>

        <div class="detail-label">反馈内容</div>

        <div class="detail-content">{{ detailRow.content || '（无文字）' }}</div>

        <div v-if="detailImageList.length" class="detail-label">相关图片（点击可预览）</div>

        <div v-if="detailImageList.length" class="detail-images">

          <el-image

            v-for="(url, idx) in detailImageList"

            :key="idx"

            class="detail-thumb"

            :src="url"

            :preview-src-list="detailImageList"

            :initial-index="idx"

            fit="cover"

            preview-teleported

            hide-on-click-modal

          />

        </div>

        <div v-else class="detail-no-img">无附图</div>

      </template>

    </el-dialog>

  </div>

</template>



<style scoped>

.toolbar {

  margin-bottom: 16px;

}

.title {

  font-size: 16px;

  font-weight: 600;

}

.pager {

  margin-top: 16px;

  display: flex;

  justify-content: flex-end;

}

.detail-meta {

  display: flex;

  flex-wrap: wrap;

  gap: 12px 20px;

  font-size: 13px;

  color: var(--el-text-color-secondary);

  margin-bottom: 16px;

}

.detail-label {

  font-size: 14px;

  font-weight: 600;

  margin-bottom: 8px;

  color: var(--el-text-color-primary);

}

.detail-content {

  white-space: pre-wrap;

  word-break: break-word;

  font-size: 14px;

  line-height: 1.6;

  padding: 12px;

  background: var(--el-fill-color-light);

  border-radius: 8px;

  margin-bottom: 16px;

}

.detail-images {

  display: flex;

  flex-wrap: wrap;

  gap: 10px;

}

.detail-thumb {

  width: 100px;

  height: 100px;

  border-radius: 8px;

  border: 1px solid var(--el-border-color);

  overflow: hidden;

  cursor: zoom-in;

}

.detail-no-img {

  font-size: 13px;

  color: var(--el-text-color-placeholder);

}

</style>

