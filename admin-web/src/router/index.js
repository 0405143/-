import { createRouter, createWebHistory } from 'vue-router'
import AdminLayout from '../vue/layout/AdminLayout.vue'
import LoginView from '../vue/views/LoginView.vue'
import DashboardView from '../vue/views/DashboardView.vue'
import UserListView from '../vue/views/UserListView.vue'
import BannerManageView from '../vue/views/BannerManageView.vue'
import BookManageView from '../vue/views/BookManageView.vue'
import CategoryManageView from '../vue/views/CategoryManageView.vue'
import VipManageView from '../vue/views/VipManageView.vue'
import FeedbackManageView from '../vue/views/FeedbackManageView.vue'
import EnterpriseManageView from '../vue/views/EnterpriseManageView.vue'
import EnterpriseApplyManageView from '../vue/views/EnterpriseApplyManageView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/login', name: 'login', component: LoginView, meta: { title: '登录', public: true } },
    {
      path: '/',
      component: AdminLayout,
      children: [
        { path: '', redirect: '/dashboard' },
        { path: 'dashboard', name: 'dashboard', component: DashboardView, meta: { title: '系统概览' } },
        { path: 'users', name: 'users', component: UserListView, meta: { title: '用户管理' } },
        { path: 'banners', name: 'banners', component: BannerManageView, meta: { title: '首页轮播' } },
        { path: 'books', name: 'books', component: BookManageView, meta: { title: '图书管理' } },
        { path: 'categories', name: 'categories', component: CategoryManageView, meta: { title: '图书分类' } },
        { path: 'vip', name: 'vip', component: VipManageView, meta: { title: 'VIP 套餐' } },
        { path: 'feedback', name: 'feedback', component: FeedbackManageView, meta: { title: '意见反馈' } },
        { path: 'enterprises', name: 'enterprises', component: EnterpriseManageView, meta: { title: '企业管理' } },
        { path: 'enterprise-apply', name: 'enterpriseApply', component: EnterpriseApplyManageView, meta: { title: '员工申请审核' } },
      ],
    },
  ],
})

router.beforeEach((to) => {
  if (to.meta.public) {
    return true
  }
  if (!localStorage.getItem('admin_token')) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }
  return true
})

router.afterEach((to) => {
  if (to.meta?.title) {
    document.title = `${to.meta.title} - 阅览阁管理后台`
  }
})

export default router
