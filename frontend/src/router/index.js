import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/login', component: () => import('../views/Login.vue') },
  {
    path: '/',
    component: () => import('../views/Layout.vue'),
    redirect: '/home',
    children: [
      { path: 'home', component: () => import('../views/Home.vue') },
      { path: 'admin/students', component: () => import('../views/admin/StudentManage.vue') },
      { path: 'admin/base', component: () => import('../views/admin/BaseData.vue') },
      { path: 'teacher/scores', component: () => import('../views/teacher/TeacherScores.vue') },
      { path: 'student/scores', component: () => import('../views/student/MyScores.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router