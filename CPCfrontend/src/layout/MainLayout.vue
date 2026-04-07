<template>
  <div class="market-container">
    <!-- Header -->
    <el-header class="market-header">
      <div class="header-left">
        <img src="https://gpu666.com/favicon.ico" alt="Logo" class="logo" />
        <span class="brand-name">算力云</span>
        <el-menu 
          mode="horizontal" 
          :ellipsis="false" 
          :default-active="$route.path" 
          class="nav-menu"
          router
        >
          <el-menu-item index="/market">轻量级算力</el-menu-item>
          <el-menu-item index="/group-buy">拼团</el-menu-item>
          <el-menu-item index="/contact">GPU裸金属</el-menu-item>
          <el-menu-item index="/ai-navigation">AI导航/排行榜</el-menu-item>
          <el-menu-item index="/llm-api-keys">大模型Token</el-menu-item>
          <el-menu-item index="/blockchain">账单区块链</el-menu-item>
        </el-menu>
      </div>
      <div class="header-right">
        <el-button text>控制台</el-button>
        <template v-if="user">
          <el-dropdown>
            <el-button text class="user-info">
              <el-avatar :size="24" :icon="UserIcon" class="avatar" />
              {{ user.username }}
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <el-button text @click="router.push('/login')">登录</el-button>
          <el-button type="primary" round @click="router.push('/register')">立即注册</el-button>
        </template>
      </div>
    </el-header>

    <el-main class="market-main">
      <router-view />
    </el-main>

    <!-- Side Toolbar -->
    <div class="side-toolbar">
      <div class="toolbar-item">
        <el-icon><ChatDotRound /></el-icon>
        <span>微信</span>
      </div>
      <div class="toolbar-item">
        <el-icon><Headset /></el-icon>
        <span>客服</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ChatDotRound, Headset, User as UserIcon } from '@element-plus/icons-vue'

const router = useRouter()
const user = ref<any>(null)

const logout = () => {
  localStorage.removeItem('user')
  user.value = null
  router.push('/login')
}

onMounted(() => {
  const savedUser = localStorage.getItem('user')
  if (savedUser) {
    user.value = JSON.parse(savedUser)
  }
})
</script>

<style scoped>
.market-container {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.market-header {
  background-color: #fff;
  border-bottom: 1px solid #dcdfe6;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 50px;
  height: 60px;
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-left {
  display: flex;
  align-items: center;
}

.logo {
  height: 32px;
  margin-right: 12px;
}

.brand-name {
  font-size: 20px;
  font-weight: bold;
  color: #409eff;
  margin-right: 40px;
}

.nav-menu {
  border-bottom: none;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  font-size: 14px;
  color: #606266;
}

.avatar {
  background-color: #409eff;
  color: #fff;
}

.market-main {
  padding: 20px 50px;
}

.side-toolbar {
  position: fixed;
  right: 20px;
  bottom: 100px;
  display: flex;
  flex-direction: column;
  gap: 12px;
  z-index: 200;
}

.toolbar-item {
  width: 50px;
  height: 50px;
  background-color: #fff;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
  font-size: 10px;
  color: #606266;
}

.toolbar-item .el-icon {
  font-size: 24px;
  margin-bottom: 2px;
}

.toolbar-item:hover {
  color: #409eff;
}
</style>
