<script setup>
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../../utils/request.js'

const router = useRouter()
const route = useRoute()
const formRef = ref()
const loading = ref(false)

const form = reactive({
  username: '',
  password: '',
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

async function onSubmit() {
  await formRef.value?.validate().catch(() => null)
  if (!form.username || !form.password) {
    return
  }
  loading.value = true
  try {
    const { data } = await request.post('/login', {
      username: form.username,
      password: form.password,
    })
    if (data.code === 1 && data.data?.token) {
      localStorage.setItem('admin_token', data.data.token)
      ElMessage.success(data.msg || '登录成功')
      const redir = route.query.redirect
      await router.push(typeof redir === 'string' && redir.startsWith('/') ? redir : '/dashboard')
    } else {
      ElMessage.error(data.msg || '登录失败')
    }
  } catch {
    // 错误提示由 src/utils/request.js 拦截器统一处理
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="login-page">
    <el-card class="login-card" shadow="hover">
      <template #header>
        <span class="title">阅览阁 · 管理后台</span>
      </template>
      <el-form ref="formRef" :model="form" :rules="rules" label-position="top" @submit.prevent="onSubmit">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" autocomplete="username" placeholder="请输入用户名" clearable />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="form.password"
            type="password"
            show-password
            autocomplete="current-password"
            placeholder="请输入密码"
            clearable
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="submit-btn" :loading="loading" native-type="submit"> 登录 </el-button>
        </el-form-item>
        <p class="hint">
          若已导入种子数据 <code>yuelange_archive_seed.sql</code>，可使用演示账号：<strong>用户名 demo</strong>、<strong>密码 123456</strong>。
          未导入时，可<strong>任意新用户名 + 密码</strong>首次登录，系统会自动注册该账号。
        </p>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  min-height: 100svh;
  display: flex;
  align-items: center;
  justify-content: center;
  /* 背景由全局 html 渐变承担，此处透明避免与 #app 叠出色差 */
  background: transparent;
  padding: 24px;
  box-sizing: border-box;
}
.login-card {
  width: 100%;
  max-width: 400px;
}
.title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}
.submit-btn {
  width: 100%;
}

.hint {
  margin: 0;
  font-size: 13px;
  line-height: 1.6;
  color: #606266;
}

.hint code {
  font-size: 12px;
}
</style>
