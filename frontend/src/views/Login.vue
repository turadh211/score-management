<template>
  <div class="login-wrap">
    <el-card class="login-card">
      <div class="title">大学成绩管理系统</div>
      <el-form :model="form" @keyup.enter="onLogin">
        <el-form-item>
          <el-input v-model="form.username" placeholder="账号" size="large" :prefix-icon="User" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="密码" size="large"
                    :prefix-icon="Lock" show-password />
        </el-form-item>
        <el-button type="primary" size="large" class="btn" :loading="loading" @click="onLogin">
          登 录
        </el-button>
      </el-form>
      <div class="tips">
        管理员 admin/admin123<br />
        教师 teacher/teacher123<br />
        学生 student/student123
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import request from '../api/request'

const router = useRouter()
const form = reactive({ username: '', password: '' })
const loading = ref(false)

const onLogin = async () => {
  if (!form.username || !form.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }
  loading.value = true
  try {
    const res = await request.post('/api/auth/login', form)
    localStorage.setItem('token', res.data.token)
    localStorage.setItem('role', res.data.user.role)
    localStorage.setItem('realName', res.data.user.realName)
    ElMessage.success('登录成功')
    router.push('/')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-wrap {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #409eff 0%, #2b5c9e 100%);
}
.login-card {
  width: 420px;
  padding: 20px 26px;
  border-radius: 10px;
}
.title {
  text-align: center;
  font-size: 22px;
  font-weight: bold;
  margin-bottom: 28px;
  color: #303133;
}
.btn {
  width: 100%;
}
.tips {
  margin-top: 18px;
  font-size: 12px;
  color: #909399;
  line-height: 1.9;
  text-align: center;
}
</style>