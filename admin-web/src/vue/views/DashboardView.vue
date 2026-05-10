<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { BarChart, LineChart, PieChart } from 'echarts/charts'
import { TooltipComponent, GridComponent, LegendComponent } from 'echarts/components'
import VChart from 'vue-echarts'
import request from '../../utils/request.js'

use([CanvasRenderer, BarChart, LineChart, PieChart, TooltipComponent, GridComponent, LegendComponent])

const router = useRouter()

const quickNav = [
  { title: '用户管理', abbr: '用', path: '/users', badgeClass: 'nav-badge-1', stat: 'users' },
  { title: '首页轮播', abbr: '轮', path: '/banners', badgeClass: 'nav-badge-2', stat: 'banners' },
  { title: '图书管理', abbr: '书', path: '/books', badgeClass: 'nav-badge-3', stat: 'books' },
  { title: '图书分类', abbr: '类', path: '/categories', badgeClass: 'nav-badge-4', stat: 'categories' },
  { title: 'VIP 套餐', abbr: 'V', path: '/vip', badgeClass: 'nav-badge-5', stat: 'vip' },
  { title: '意见反馈', abbr: '馈', path: '/feedback', badgeClass: 'nav-badge-6', stat: 'feedback' },
]

const loading = ref(false)
const stats = ref(null)
const charts = ref(null)
const updatedAt = ref('')

const palette = ['#7c3aed', '#6366f1', '#3b82f6', '#0ea5e9', '#14b8a6', '#22c55e', '#eab308', '#f97316', '#ec4899']

function toPieSeriesData(list) {
  if (!list?.length) return []
  return list.map((x) => ({ name: x.name, value: Number(x.value) || 0 }))
}

function piePurchase(title, list, donut, emptyLabel) {
  const data = toPieSeriesData(list)
  return {
    color: palette,
    tooltip: {
      trigger: 'item',
      confine: true,
      formatter: (p) => {
        const name = p.name ?? ''
        const v = p.value ?? 0
        const pct = p.percent != null ? Number(p.percent).toFixed(1) : '0'
        return `${name}<br/>订单数：${Number(v).toLocaleString('zh-CN')}（${pct}%）`
      },
    },
    legend: {
      type: 'scroll',
      bottom: 4,
      icon: 'circle',
      textStyle: { color: '#64748b', fontSize: 11 },
    },
    series: [
      {
        name: title,
        type: 'pie',
        radius: donut ? ['42%', '68%'] : ['0%', '62%'],
        center: ['50%', donut ? '44%' : '46%'],
        avoidLabelOverlap: true,
        itemStyle: {
          borderRadius: 6,
          borderColor: '#fff',
          borderWidth: 2,
        },
        label: {
          color: '#475569',
          formatter: '{b}\n{d}%',
        },
        labelLine: { length: 12, length2: 8 },
        data: data.length ? data : [{ name: emptyLabel, value: 1, itemStyle: { color: '#e2e8f0' } }],
      },
    ],
  }
}

const optBookPaidByBook = computed(() =>
  piePurchase(
    '已支付 · 单本按图书',
    charts.value?.bookPaidByBook,
    true,
    '暂无已支付单本订单',
  ),
)
const optVipPaidByPackage = computed(() =>
  piePurchase(
    '已支付 · VIP 按套餐',
    charts.value?.vipPaidByPackage,
    true,
    '暂无已支付 VIP 订单',
  ),
)

function rowsToAxis(list) {
  if (!list?.length) return { names: [], vals: [] }
  return {
    names: list.map((x) => x.name ?? ''),
    vals: list.map((x) => Number(x.value) || 0),
  }
}

/** 纵向柱状图：类目在 X 轴 */
function barVertical(list, colorStops, bottomPad = 28) {
  const { names, vals } = rowsToAxis(list)
  const rotate = names.some((n) => String(n).length > 7) ? 28 : 0
  return {
    color: palette,
    tooltip: {
      trigger: 'axis',
      confine: true,
      axisPointer: { type: 'shadow' },
    },
    grid: { left: 8, right: 12, top: 32, bottom: bottomPad + (rotate ? 18 : 0), containLabel: true },
    xAxis: {
      type: 'category',
      data: names.length ? names : ['—'],
      axisLabel: { color: '#64748b', fontSize: 11, interval: 0, rotate },
      axisLine: { lineStyle: { color: '#cbd5e1' } },
      axisTick: { show: false },
    },
    yAxis: {
      type: 'value',
      minInterval: 1,
      splitLine: { lineStyle: { type: 'dashed', color: '#e2e8f0' } },
      axisLabel: { color: '#94a3b8', fontSize: 11 },
    },
    series: [
      {
        type: 'bar',
        data: names.length ? vals : [0],
        barMaxWidth: 44,
        itemStyle: {
          borderRadius: [8, 8, 0, 0],
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: colorStops,
          },
        },
      },
    ],
  }
}

const optUserRegisterLine = computed(() => {
  const rows = charts.value?.userNewLast7Days || []
  const names = rows.map((x) => x.name)
  const vals = rows.map((x) => Number(x.value) || 0)
  return {
    color: palette,
    tooltip: { trigger: 'axis', confine: true },
    grid: { left: 8, right: 12, top: 32, bottom: 8, containLabel: true },
    xAxis: {
      type: 'category',
      data: names,
      boundaryGap: false,
      axisLabel: { color: '#64748b', fontSize: 11 },
      axisLine: { lineStyle: { color: '#cbd5e1' } },
      axisTick: { show: false },
    },
    yAxis: {
      type: 'value',
      minInterval: 1,
      splitLine: { lineStyle: { type: 'dashed', color: '#e2e8f0' } },
      axisLabel: { color: '#94a3b8', fontSize: 11 },
    },
    series: [
      {
        type: 'line',
        name: '新注册用户',
        data: vals,
        smooth: true,
        symbol: 'circle',
        symbolSize: 7,
        lineStyle: { width: 3, color: '#6366f1' },
        itemStyle: { color: '#6366f1' },
        areaStyle: {
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: [
              { offset: 0, color: 'rgba(99, 102, 241, 0.28)' },
              { offset: 1, color: 'rgba(99, 102, 241, 0.02)' },
            ],
          },
        },
      },
    ],
  }
})

const optCategoryBar = computed(() =>
  barVertical(
    charts.value?.categoryBookCounts,
    [
      { offset: 0, color: '#a78bfa' },
      { offset: 1, color: '#7c3aed' },
    ],
    32,
  ),
)

async function load() {
  loading.value = true
  try {
    const [r1, r2] = await Promise.all([
      request.get('/admin/stats/overview'),
      request.get('/admin/stats/charts'),
    ])
    stats.value = r1.data?.data ?? null
    charts.value = r2.data?.data ?? null
    updatedAt.value = new Date().toLocaleString('zh-CN')
  } finally {
    loading.value = false
  }
}

onMounted(load)

function fmt(n) {
  if (n == null || Number.isNaN(Number(n))) return '—'
  return Number(n).toLocaleString('zh-CN')
}

function go(path) {
  router.push(path)
}

function onNavKey(e, path) {
  if (e.key === 'Enter' || e.key === ' ') {
    e.preventDefault()
    go(path)
  }
}

function navStatLine(item) {
  const s = stats.value
  if (!s) return '点击进入'
  switch (item.stat) {
    case 'users':
      return `注册用户 ${fmt(s.userTotal)} · 近7天活跃 ${fmt(s.userActive7d)}`
    case 'banners':
      return `上架 ${fmt(s.bannerOnline)} / 共 ${fmt(s.bannerTotal)} 条`
    case 'books':
      return `共 ${fmt(s.bookTotal)} 本 · 上架 ${fmt(s.bookOnline)}`
    case 'categories':
      return `分类 ${fmt(s.categoryTotal)} 个`
    case 'vip':
      return `已付订单 ${fmt(s.vipOrderPaid)} 笔`
    case 'feedback':
      return `累计 ${fmt(s.feedbackTotal)} 条`
    default:
      return '点击进入'
  }
}
</script>

<template>
  <div class="dash" v-loading="loading">
    <div class="page-head">
      <div>
        <h1 class="h1">系统概览</h1>
        <p class="sub">小程序与后台共用数据库 · 实时汇总 · 上次刷新 {{ updatedAt || '—' }}</p>
      </div>
      <el-button type="primary" class="refresh-btn" round @click="load">刷新数据</el-button>
    </div>

    <el-row :gutter="16" class="nav-row">
      <el-col
        v-for="item in quickNav"
        :key="item.path"
        :xs="24"
        :sm="12"
        :md="8"
        :lg="4"
        class="nav-col"
      >
        <div
          class="nav-card"
          role="button"
          tabindex="0"
          :aria-label="`进入${item.title}`"
          @click="go(item.path)"
          @keydown="onNavKey($event, item.path)"
        >
          <div class="nav-card-icon" :class="item.badgeClass">{{ item.abbr }}</div>
          <div class="nav-card-main">
            <div class="nav-card-title">{{ item.title }}</div>
            <div class="nav-card-stat">{{ navStatLine(item) }}</div>
          </div>
          <span class="nav-card-arrow" aria-hidden="true">›</span>
        </div>
      </el-col>
    </el-row>

    <template v-if="stats && charts">
      <div class="charts-wrap">
        <el-row :gutter="18">
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">已支付单本 · 用户购买图书分布</div>
              <p class="chart-desc">仅统计已支付单本订单笔数；Top 8 图书，其余归入「其他」</p>
              <v-chart class="chart chart-tall" :option="optBookPaidByBook" autoresize />
            </div>
          </el-col>
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">已支付 VIP · 用户购买套餐分布</div>
              <p class="chart-desc">仅统计已支付 VIP 订单；Top 8 套餐，其余归入「其他」</p>
              <v-chart class="chart chart-tall" :option="optVipPaidByPackage" autoresize />
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="18" class="chart-row-gap">
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">近 7 日 · 新用户注册</div>
              <p class="chart-desc">按注册日期（create_time）统计</p>
              <v-chart class="chart chart-tall" :option="optUserRegisterLine" autoresize />
            </div>
          </el-col>
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">各分类 · 图书数量</div>
              <p class="chart-desc">每个分类下图书本数</p>
              <v-chart class="chart chart-tall" :option="optCategoryBar" autoresize />
            </div>
          </el-col>
        </el-row>
      </div>
    </template>
  </div>
</template>

<style scoped>
.dash {
  max-width: 1400px;
  margin: 0 auto;
}

.page-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 16px;
  margin-bottom: 22px;
}

.h1 {
  margin: 0 0 6px;
  font-size: 24px;
  font-weight: 800;
  color: #0f172a;
  letter-spacing: 0.02em;
}

.sub {
  margin: 0;
  font-size: 13px;
  color: #64748b;
}

.refresh-btn {
  background: linear-gradient(90deg, #6366f1, #7c3aed);
  border: none;
  padding: 10px 22px;
}

.nav-row {
  margin-bottom: 8px;
}

.nav-col {
  display: flex;
  margin-bottom: 16px;
}

.nav-card {
  flex: 1;
  width: 100%;
  min-height: 118px;
  box-sizing: border-box;
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 16px 14px 16px 16px;
  background: #fff;
  border-radius: 14px;
  border: 1px solid rgba(148, 163, 184, 0.14);
  box-shadow: 0 4px 20px rgba(15, 23, 42, 0.06);
  cursor: pointer;
  outline: none;
  transition:
    transform 0.15s ease,
    box-shadow 0.15s ease,
    border-color 0.15s ease;
}

.nav-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 10px 28px rgba(99, 102, 241, 0.12);
  border-color: rgba(99, 102, 241, 0.35);
}

.nav-card:focus-visible {
  box-shadow: 0 0 0 3px rgba(99, 102, 241, 0.35);
}

.nav-card-icon {
  width: 48px;
  height: 48px;
  border-radius: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  font-weight: 800;
  color: #fff;
  flex-shrink: 0;
}

.nav-badge-1 {
  background: linear-gradient(135deg, #6366f1, #4f46e5);
}
.nav-badge-2 {
  background: linear-gradient(135deg, #0ea5e9, #0284c7);
}
.nav-badge-3 {
  background: linear-gradient(135deg, #10b981, #059669);
}
.nav-badge-4 {
  background: linear-gradient(135deg, #a855f7, #7c3aed);
}
.nav-badge-5 {
  background: linear-gradient(135deg, #f59e0b, #d97706);
}
.nav-badge-6 {
  background: linear-gradient(135deg, #f97316, #ea580c);
}

.nav-card-main {
  flex: 1;
  min-width: 0;
}

.nav-card-title {
  font-size: 15px;
  font-weight: 700;
  color: #0f172a;
}

.nav-card-stat {
  margin-top: 6px;
  font-size: 12px;
  line-height: 1.45;
  color: #64748b;
}

.nav-card-arrow {
  flex-shrink: 0;
  font-size: 22px;
  font-weight: 300;
  color: #94a3b8;
  line-height: 1;
}

.charts-wrap {
  margin-top: 8px;
}

.chart-card {
  background: #fff;
  border-radius: 16px;
  padding: 16px 16px 8px;
  margin-bottom: 18px;
  border: 1px solid rgba(148, 163, 184, 0.12);
  box-shadow: 0 4px 24px rgba(15, 23, 42, 0.06);
}

.chart-title {
  font-size: 15px;
  font-weight: 700;
  color: #1e293b;
  padding: 4px 6px 0 8px;
}

.chart-desc {
  margin: 0 0 6px;
  padding: 0 8px;
  font-size: 12px;
  line-height: 1.45;
  color: #94a3b8;
}

.chart {
  height: 300px;
  width: 100%;
}

.chart-tall {
  height: 340px;
}

.chart-row-gap {
  margin-top: 0;
}
</style>
