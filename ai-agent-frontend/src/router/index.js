import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView
  },
  {
    path: '/love-chat',
    name: 'love-chat',
    component: () => import('../views/LoveChatView.vue')
  },
  {
    path: '/manus-chat',
    name: 'manus-chat',
    component: () => import('../views/ManusChatView.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
