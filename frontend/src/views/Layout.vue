<template>
  <el-container class="layout">
    <el-header class="top-header">
      <div class="brand">成绩管理系统</div>
      <el-menu :default-active="$route.path" router mode="horizontal" class="top-menu">
        <el-menu-item index="/home">首页</el-menu-item>
        <el-menu-item v-if="role === 'admin'" index="/admin/students">学生管理</el-menu-item>
        <el-menu-item v-if="role === 'admin'" index="/admin/base">基础数据</el-menu-item>
        <el-menu-item v-if="role === 'teacher'" index="/teacher/scores">成绩录入</el-menu-item>
        <el-menu-item v-if="role === 'student'" index="/student/scores">我的成绩</el-menu-item>
      </el-menu>
      <div class="user-area">
        <span class="welcome">{{ roleText }}，{{ realName }}</span>
        <el-button type="danger" plain size="small" @click="logout">退出</el-button>
      </div>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const role = localStorage.getItem('role')
const realName = localStorage.getItem('realName')
const roleText = computed(() => ({
  admin: '管理员', teacher: '老师', student: '同学'
}[role] || '用户'))

const logout = () => {
  localStorage.clear()
  router.push('/login')
}
</script>

<style scoped>
.layout { height: 100vh; }
.top-header {
  display: flex;
  align-items: center;
  background: #304156;
  height: 60px;
  padding: 0 14px;
  gap: 16px;
}
.brand { color: #fff; font-size: 16px; font-weight: bold; white-space: nowrap; }
.top-menu {
  flex: 1;
  background: #304156;
  border-bottom: none;
  min-width: 0;
}
.top-menu :deep(.el-menu-item) { color: #bfcbd9; }
.user-area { display: flex; align-items: center; gap: 10px; white-space: nowrap; }
.welcome { color: #dcdfe6; font-size: 13px; }
</style>