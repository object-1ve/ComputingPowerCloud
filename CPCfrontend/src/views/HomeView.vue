<template>
  <div class="market-content">
    <!-- Filter Section -->
    <el-card class="filter-card">
      <div class="filter-row">
        <span class="filter-label">计费方式:</span>
        <el-radio-group v-model="filter.billingType">
          <el-radio-button label="minute">按分钟计费</el-radio-button>
          <el-radio-button label="day">包日</el-radio-button>
          <el-radio-button label="week">包周</el-radio-button>
          <el-radio-button label="month">包月</el-radio-button>
        </el-radio-group>
      </div>
      <div class="filter-row">
        <span class="filter-label">连接区域:</span>
        <el-radio-group v-model="filter.regionId">
          <el-radio-button v-for="r in regions" :key="r.id" :label="r.id">{{ r.name }}</el-radio-button>
        </el-radio-group>
      </div>
      <div class="filter-row">
        <span class="filter-label">GPU型号:</span>
        <el-radio-group v-model="filter.gpuModel">
          <el-radio-button v-for="m in gpuModels" :key="m" :label="m">{{ m }}</el-radio-button>
        </el-radio-group>
      </div>
      <div class="filter-row">
        <span class="filter-label">GPU空闲数量:</span>
        <el-radio-group v-model="filter.gpuCount">
          <el-radio-button v-for="count in gpuCounts" :key="count" :label="count">{{ count }}</el-radio-button>
        </el-radio-group>
      </div>
    </el-card>

    <!-- GPU List -->
    <div class="gpu-grid">
      <el-row :gutter="24">
        <el-col v-for="gpu in gpus" :key="gpu.id" :xs="24" :sm="12" :md="8" :lg="6">
          <el-card class="gpu-card" shadow="hover" :body-style="{ padding: '0px' }">
            <div class="gpu-card-header">
              {{ gpu.name }} / {{ gpu.vram }}
            </div>
            <div class="gpu-card-body">
              <div class="spec-list">
                <div class="spec-item">
                  <span class="spec-label">显存</span>
                  <span class="spec-value">{{ gpu.vram }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">主机</span>
                  <span class="spec-value">{{ gpu.host }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">地区</span>
                  <span class="spec-value">{{ regions.find(r => r.id === gpu.regionId)?.name }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">CPU</span>
                  <span class="spec-value">{{ gpu.cpuInfo }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">内存</span>
                  <span class="spec-value">{{ gpu.ramInfo }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">系统盘</span>
                  <span class="spec-value">{{ gpu.systemDisk }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">数据盘</span>
                  <span class="spec-value">{{ gpu.dataDisk }}</span>
                </div>
                <div class="spec-item">
                  <span class="spec-label">空闲GPU</span>
                  <span class="spec-value">
                    <el-tag type="success" effect="light" class="free-gpu-tag">{{ gpu.availableGpu }}/{{ gpu.totalGpu }}</el-tag>
                  </span>
                </div>
              </div>

              <div class="gpu-price-section">
                <span class="currency">¥</span>
                <span class="price-value">{{ gpu.price }}</span>
                <span class="price-unit">/{{ gpu.unit }}</span>
              </div>

              <div class="gpu-action">
                <el-button type="primary" class="subscribe-btn-large">立即订阅</el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- Empty State -->
    <div v-if="gpus.length === 0" class="empty-state">
      <el-empty description="暂无可用GPU资源" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, watch } from 'vue'
import { getRegions, getGpuResources, getGpuModelsByRegion } from '@/api'

interface Region {
  id: number;
  name: string;
}

interface GpuResource {
  id: number;
  name: string;
  vram: string;
  host: string;
  regionId: number;
  cpuInfo: string;
  ramInfo: string;
  systemDisk: string;
  dataDisk: string;
  totalGpu: number;
  availableGpu: number;
  price: string;
  unit: string;
}

const regions = ref<Region[]>([])
const gpuModels = ref<string[]>([])
const gpuCounts = [1, 2, 3, 4, 5, 6, 7, 8]

const filter = reactive({
  billingType: 'minute',
  regionId: null as number | null,
  gpuModel: '',
  gpuCount: 1
})

const gpus = ref<GpuResource[]>([])

const fetchRegions = async () => {
  try {
    const res: any = await getRegions()
    if (res.code === 200) {
      regions.value = res.data
      if (regions.value.length > 0) {
        filter.regionId = regions.value[0].id
      }
    }
  } catch (error) {
    console.error('获取区域列表失败', error)
  }
}

const fetchGpuModels = async (regionId: number) => {
  try {
    const res: any = await getGpuModelsByRegion(regionId)
    if (res.code === 200) {
      gpuModels.value = res.data
      // 如果当前选中的型号不在新列表中，或者当前没选中型号，则选中第一个
      if (gpuModels.value.length > 0) {
        if (!filter.gpuModel || !gpuModels.value.includes(filter.gpuModel)) {
          filter.gpuModel = gpuModels.value[0]
        }
      } else {
        filter.gpuModel = ''
      }
    }
  } catch (error) {
    console.error('获取GPU型号失败', error)
  }
}

const fetchGpuResources = async () => {
  if (filter.regionId === null) return
  
  try {
    const params = {
      regionId: filter.regionId,
      model: filter.gpuModel || undefined,
      minAvailableGpu: filter.gpuCount || undefined
    }
    const res: any = await getGpuResources(params)
    if (res.code === 200) {
      gpus.value = res.data
    }
  } catch (error) {
    console.error('获取GPU资源列表失败', error)
  }
}

onMounted(() => {
  fetchRegions()
})

// 监听区域变化，更新型号列表
watch(() => filter.regionId, (newRegionId) => {
  if (newRegionId !== null) {
    fetchGpuModels(newRegionId)
  }
})

watch(() => [filter.regionId, filter.gpuModel, filter.gpuCount], () => {
  fetchGpuResources()
}, { immediate: true })

</script>

<style scoped>
.market-content {
  max-width: 1400px;
  margin: 0 auto;
}

.filter-card {
  margin-bottom: 24px;
}

.filter-row {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
}

.filter-row:last-child {
  margin-bottom: 0;
}

.filter-label {
  width: 100px;
  font-weight: bold;
  color: #606266;
}

:deep(.el-radio-button) {
  margin-right: 12px;
  margin-bottom: 8px;
}

:deep(.el-radio-button__inner) {
  border: 1px solid #dcdfe6 !important;
  border-left: 1px solid #dcdfe6 !important;
  border-radius: 4px !important;
}

:deep(.el-radio-button:first-child .el-radio-button__inner) {
  border-radius: 4px !important;
}

:deep(.el-radio-button:last-child) {
  margin-right: 0;
}

.gpu-grid {
  margin-top: 24px;
}

.gpu-card {
  margin-bottom: 24px;
  border-radius: 16px;
  overflow: hidden;
  border: 1px solid #ebeef5;
  transition: all 0.3s;
}

.gpu-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1) !important;
}

.gpu-card-header {
  background-color: #f0f5ff;
  padding: 16px 20px;
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  border-bottom: 1px solid #e4e7ed;
}

.gpu-card-body {
  padding: 24px 20px;
}

.spec-list {
  margin-bottom: 24px;
}

.spec-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  font-size: 14px;
  position: relative;
  padding-left: 12px;
}

.spec-item::before {
  content: "";
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 4px;
  background-color: #dcdfe6;
  border-radius: 50%;
}

.spec-label {
  color: #909399;
}

.spec-value {
  color: #303133;
  font-weight: 500;
}

.free-gpu-tag {
  border-radius: 4px;
  font-weight: bold;
}

.gpu-price-section {
  text-align: center;
  margin-bottom: 24px;
  color: #f56c6c;
  font-weight: bold;
}

.currency {
  font-size: 20px;
  margin-right: 2px;
}

.price-value {
  font-size: 28px;
}

.price-unit {
  font-size: 16px;
}

.gpu-action {
  padding: 0 4px;
}

.subscribe-btn-large {
  width: 100%;
  height: 48px;
  font-size: 18px;
  font-weight: bold;
  border-radius: 12px;
}

.empty-state {
  padding: 60px 0;
}
</style>
