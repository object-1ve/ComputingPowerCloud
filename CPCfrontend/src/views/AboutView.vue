<template>
  <div class="about">
    <h1>This is an about page</h1>
    <el-button @click="$router.push('/')">Go to Home</el-button>
  </div>
</template>

<script setup lang="ts">
// About logic here
</script>

<style scoped>
.about {
  text-align: center;
  margin-top: 60px;
}
</style>
