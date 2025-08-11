<template>
  <div class="booking-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>课程预约管理</span>
        </div>
      </template>

      <el-table
        v-loading="loading"
        :data="bookingList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="memberName" label="会员姓名" width="120" />
        <el-table-column prop="courseName" label="课程名称" width="180" />
        <el-table-column prop="coachName" label="教练" width="120" />
        <el-table-column prop="scheduleTime" label="上课时间" width="200" />
        <el-table-column prop="bookingTime" label="预约时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.bookingTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="attendanceStatus" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.attendanceStatus)">
              {{ getStatusText(row.attendanceStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-button type="success" size="small" @click="handleConfirm(row)">
              确认
            </el-button>
            <el-button type="warning" size="small" @click="handleCancel(row)">
              取消
            </el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { courseBookingApi } from '@/api/courseBooking'

// 预约列表
const bookingList = ref([])

// 加载状态
const loading = ref(false)

// 获取预约列表
const fetchBookingList = async () => {
  try {
    loading.value = true
    const response = await courseBookingApi.getList()
    bookingList.value = response.data
  } catch (error) {
    console.error('获取预约列表失败:', error)
    ElMessage.error('获取预约列表失败')
  } finally {
    loading.value = false
  }
}

// 确认预约
const handleConfirm = async (row) => {
  try {
    await ElMessageBox.confirm('确定要确认该预约吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await courseBookingApi.confirm(row.id)
    ElMessage.success('确认成功')
    fetchBookingList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('确认预约失败:', error)
      ElMessage.error('确认预约失败')
    }
  }
}

// 取消预约
const handleCancel = async (row) => {
  try {
    await ElMessageBox.confirm('确定要取消该预约吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await courseBookingApi.cancel(row.id)
    ElMessage.success('取消成功')
    fetchBookingList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消预约失败:', error)
      ElMessage.error('取消预约失败')
    }
  }
}

// 删除预约
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该预约吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await courseBookingApi.delete(row.id)
    ElMessage.success('删除成功')
    fetchBookingList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除预约失败:', error)
      ElMessage.error('删除预约失败')
    }
  }
}

// 格式化日期时间
const formatDateTime = (dateTimeStr) => {
  if (!dateTimeStr) return ''
  const date = new Date(dateTimeStr)
  return date.toLocaleString('zh-CN', { hour12: false })
}

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN')
}

// 获取状态类型
const getStatusType = (status) => {
  const typeMap = {
    'PENDING': 'warning',
    'CONFIRMED': 'success',
    'CANCELLED': 'danger'
  }
  return typeMap[status] || ''
}

// 获取状态文本
const getStatusText = (status) => {
  const textMap = {
    'PENDING': '待确认',
    'CONFIRMED': '已确认',
    'CANCELLED': '已取消'
  }
  return textMap[status] || status
}

onMounted(() => {
  fetchBookingList()
})
</script>

<style scoped>
.booking-list {
  padding: 20px;
}

.card-header {
  font-weight: bold;
  color: #333;
}
</style> 