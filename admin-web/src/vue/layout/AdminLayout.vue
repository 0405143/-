<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox } from 'element-plus'
import request from '../../utils/request.js'

const route = useRoute()
const router = useRouter()
const userinfo = ref(null)

const activeMenu = computed(() => route.path)

onMounted(async () => {
  try {
    const { data } = await request.get('/archive/profile/index')
    if (data.code === 1 || data.code === 200) {
      userinfo.value = data.data?.userinfo || data.data?.user_info || null
    }
  } catch {
    userinfo.value = null
  }
})

async function logout() {
  try {
    await ElMessageBox.confirm('确定退出登录？', '提示', { type: 'warning' })
  } catch {
    return
  }
  localStorage.removeItem('admin_token')
  await router.push('/login')
}
</script>

<template>
  <el-container class="layout-shell" direction="horizontal">
    <el-aside width="240px" class="side-dark">
      <div class="side-brand">
        <span class="side-brand-mark" />
        <span>管理菜单</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        class="dark-menu"
        background-color="transparent"
        text-color="rgba(226, 232, 240, 0.82)"
        active-text-color="#fff"
      >
        <el-menu-item index="/dashboard">
          <span class="mi">系统概览</span>
        </el-menu-item>
        <el-menu-item index="/users">
          <span class="mi">用户管理</span>
        </el-menu-item>
        <el-menu-item index="/banners">
          <span class="mi">首页轮播</span>
        </el-menu-item>
        <el-menu-item index="/books">
          <span class="mi">图书管理</span>
        </el-menu-item>
        <el-menu-item index="/categories">
          <span class="mi">图书分类</span>
        </el-menu-item>
        <el-menu-item index="/vip">
          <span class="mi">VIP 套餐</span>
        </el-menu-item>
        <el-menu-item index="/feedback">
          <span class="mi">意见反馈</span>
        </el-menu-item>
        <el-menu-item index="/enterprises">
          <span class="mi">企业管理</span>
        </el-menu-item>
        <el-menu-item index="/enterprise-apply">
          <span class="mi">员工申请审核</span>
        </el-menu-item>
      </el-menu>
      <div class="side-footer">
        <span class="pulse-dot" aria-hidden="true" />
        <span>系统运行中</span>
      </div>
    </el-aside>

    <el-container class="layout-right" direction="vertical">
      <el-header class="top-bar" height="64px">
        <div class="top-left">
          <div class="platform-name">阅览阁</div>
          <div class="platform-sub">超级管理员后台</div>
        </div>
        <div class="top-right">
          <template v-if="userinfo">
            <el-avatar :size="40" :src="userinfo.avatar || undefined" class="avatar">
              {{ (userinfo.nickname || userinfo.name || '?').slice(0, 1) }}
            </el-avatar>
            <div class="user-block">
              <div class="user-line">
                <span class="user-name">{{ userinfo.nickname || userinfo.name || '用户' }}</span>
                <el-tag size="small" type="primary" effect="dark" class="role-tag">管理员</el-tag>
              </div>
            </div>
          </template>
          <template v-else>
            <span class="guest-label">已登录</span>
          </template>
          <el-button type="danger" plain size="small" class="logout-btn" @click="logout">退出</el-button>
        </div>
      </el-header>
      <el-main class="main-area">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<style scoped>
/* 整页不滚动：仅右侧主内容区纵向滚动 */
.layout-shell {
  height: 100vh;
  height: 100svh;
  max-height: 100vh;
  max-height: 100svh;
  overflow: hidden;
  background: #e8ecf4;
}

.side-dark {
  flex-shrink: 0;
  height: 100%;
  max-height: 100%;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  background: linear-gradient(165deg, #1e1b4b 0%, #312e81 42%, #1e1638 100%);
  box-shadow: 4px 0 24px rgba(30, 27, 75, 0.35);
  padding: 20px 0 16px;
  box-sizing: border-box;
}

.side-brand {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 0 22px 18px;
  font-size: 15px;
  font-weight: 600;
  color: #f1f5f9;
  letter-spacing: 0.02em;
}

.side-brand-mark {
  width: 8px;
  height: 28px;
  border-radius: 4px;
  background: linear-gradient(180deg, #a78bfa 0%, #6366f1 100%);
}

.dark-menu {
  flex: 1;
  min-height: 0;
  overflow-y: auto;
  overflow-x: hidden;
  border-right: none !important;
  padding: 0 10px;
}

.dark-menu :deep(.el-menu-item) {
  position: relative;
  height: 46px;
  line-height: 46px;
  margin: 4px 0;
  border-radius: 10px;
  border: none !important;
}

.dark-menu :deep(.el-menu-item:hover) {
  background: rgba(255, 255, 255, 0.08) !important;
}

.dark-menu :deep(.el-menu-item.is-active) {
  background: linear-gradient(90deg, rgba(124, 58, 237, 0.55) 0%, rgba(59, 130, 246, 0.28) 100%) !important;
  box-shadow: 0 4px 14px rgba(0, 0, 0, 0.2);
}

.dark-menu :deep(.el-menu-item.is-active::before) {
  content: '';
  position: absolute;
  left: 6px;
  top: 50%;
  transform: translateY(-50%);
  width: 3px;
  height: 18px;
  border-radius: 2px;
  background: #c4b5fd;
}

.mi {
  font-size: 14px;
}

.side-footer {
  margin-top: auto;
  padding: 14px 22px 6px;
  font-size: 12px;
  color: rgba(226, 232, 240, 0.65);
  display: flex;
  align-items: center;
  gap: 8px;
}

.pulse-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #34d399;
  box-shadow: 0 0 0 0 rgba(52, 211, 153, 0.7);
  animation: pulse 2s ease-out infinite;
}

@keyframes pulse {
  0% {
    box-shadow: 0 0 0 0 rgba(52, 211, 153, 0.55);
  }
  70% {
    box-shadow: 0 0 0 8px rgba(52, 211, 153, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(52, 211, 153, 0);
  }
}

.layout-right {
  flex: 1;
  min-width: 0;
  min-height: 0;
  height: 100%;
  max-height: 100%;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  background: linear-gradient(180deg, #eef1f8 0%, #e4e9f2 100%);
}

.top-bar {
  flex-shrink: 0;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 28px;
  background: rgba(255, 255, 255, 0.92);
  backdrop-filter: blur(10px);
  border-bottom: 1px solid rgba(148, 163, 184, 0.25);
  box-shadow: 0 1px 0 rgba(255, 255, 255, 0.8) inset;
}

.platform-name {
  font-size: 18px;
  font-weight: 700;
  color: #1e293b;
  letter-spacing: 0.04em;
}

.platform-sub {
  font-size: 12px;
  color: #64748b;
  margin-top: 2px;
}

.top-right {
  display: flex;
  align-items: center;
  gap: 14px;
}

.avatar {
  flex-shrink: 0;
  border: 2px solid #e0e7ff;
}

.user-block {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.user-line {
  display: flex;
  align-items: center;
  gap: 8px;
}

.user-name {
  font-size: 14px;
  font-weight: 600;
  color: #334155;
}

.role-tag {
  border: none;
  background: linear-gradient(90deg, #6366f1, #7c3aed) !important;
}

.guest-label {
  font-size: 14px;
  color: #94a3b8;
}

.logout-btn {
  margin-left: 4px;
}

.main-area {
  flex: 1;
  min-height: 0;
  overflow-y: auto;
  overflow-x: hidden;
  padding: 22px 26px 32px;
  box-sizing: border-box;
}
</style>
