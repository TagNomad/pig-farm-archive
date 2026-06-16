<template>
  <div class="login-page">
    <section class="login-visual" :style="heroStyle">
      <h1>生猪养殖档案管理系统</h1>
      <p>围绕圈舍、生猪个体档案、免疫转群、出栏收益与成本统计建立可追溯的数字化管理链路。</p>
    </section>
    <section class="login-panel">
      <h2>登录系统</h2>
      <p class="hint">使用角色账号进入对应业务工作台</p>
      <el-form :model="form" label-position="top" @keyup.enter="submit">
        <el-form-item label="用户名">
          <el-input v-model="form.username" size="large" placeholder="admin" prefix-icon="User" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" size="large" type="password" show-password placeholder="123456" prefix-icon="Lock" />
        </el-form-item>
        <el-button type="primary" size="large" :loading="loading" style="width: 100%" @click="submit">
          登录
        </el-button>
      </el-form>
      <div class="login-demo">
        演示账号：admin / breeder / feeder / manager<br />
        默认密码：123456
      </div>
    </section>
  </div>
</template>

<script setup>
import { computed, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { authApi } from '../api/modules'
import { setAuth } from '../stores/auth'
import { visuals } from '../assets/visuals'

const router = useRouter()
const loading = ref(false)
const form = reactive({
  username: 'admin',
  password: '123456'
})
const heroStyle = computed(() => ({
  backgroundImage: `linear-gradient(135deg, rgba(19, 45, 42, 0.84), rgba(24, 86, 70, 0.68)), url(${visuals.loginHero})`
}))

async function submit() {
  if (!form.username || !form.password) {
    ElMessage.warning('请输入用户名和密码')
    return
  }
  loading.value = true
  try {
    const result = await authApi.login(form)
    setAuth(result.token, result.user)
    router.push('/dashboard')
  } finally {
    loading.value = false
  }
}
</script>
