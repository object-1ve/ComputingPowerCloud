<template>
  <div class="home">
    <h1>Welcome to Computing Power Cloud</h1>
    <el-button type="primary" @click="increment">
      Count is: {{ appStore.count }}
    </el-button>
  </div>
</template>

<script setup lang="ts">
import { useAppStore } from '@/store'

const appStore = useAppStore()

const increment = () => {
  appStore.increment()
}
</script>

<style scoped>
.home {
  text-align: center;
  margin-top: 60px;
}
</style>
