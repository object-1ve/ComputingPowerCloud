import { createRouter, createWebHistory, RouteRecordRaw } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import MainLayout from '../layout/MainLayout.vue'
import { ElMessage } from 'element-plus'

const routes: Array<RouteRecordRaw> = [
  {
    path: '/',
    component: MainLayout,
    redirect: '/market',
    children: [
      {
        path: 'market',
        name: 'market',
        component: HomeView,
        meta: { requiresAuth: true }
      },
      {
        path: 'group-buy',
        name: 'group-buy',
        component: () => import('../views/ComingSoon.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'contact',
        name: 'contact',
        component: () => import('../views/ComingSoon.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'ai-navigation',
        name: 'ai-navigation',
        component: () => import('../views/ComingSoon.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'llm-api-keys',
        name: 'llm-api-keys',
        component: () => import('../views/ComingSoon.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'blockchain',
        name: 'blockchain',
        component: () => import('../views/ComingSoon.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'about',
        name: 'about',
        meta: { requiresAuth: true },
        component: () => import('../views/AboutView.vue')
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('../views/LoginView.vue')
  },
  {
    path: '/register',
    name: 'register',
    component: () => import('../views/RegisterView.vue')
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

router.beforeEach((to, from, next) => {
  const user = localStorage.getItem('user')
  
  if (to.meta.requiresAuth && !user) {
    ElMessage.warning('请先登录后再访问算力云')
    next('/login')
  } else {
    next()
  }
})

export default router
