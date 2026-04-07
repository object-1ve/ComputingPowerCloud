<template>
  <div class="coming-soon">
    <el-result icon="info" title="功能开发中" sub-title="该页面正在紧急开发中，敬请期待！">
      <template #extra>
        <el-button type="primary" @click="$router.push('/market')">返回算力市场</el-button>
      </template>
    </el-result>
  </div>
</template>

<style scoped>
.coming-soon {
  height: 80vh;
  display: flex;
  justify-content: center;
  align-items: center;
}
</style>
