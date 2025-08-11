<template>
  <div class="course-schedule-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>课程安排列表 (共 {{ scheduleList.length }} 条记录)</span>
          <el-button type="primary" @click="handleAdd">添加课程</el-button>
        </div>
      </template>

      <el-table :data="scheduleList" border>
        <el-table-column prop="courseName" label="课程名称" />
        <el-table-column prop="coachName" label="教练" />
        <el-table-column prop="scheduleTime" label="上课时间" />
        <el-table-column prop="duration" label="课程时长（分钟）" />
        <el-table-column prop="maxParticipants" label="最大容量" />
        <el-table-column prop="currentParticipants" label="当前人数" />
        <el-table-column prop="status" label="状态" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button type="primary" link @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="danger" link @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { courseScheduleApi } from '@/api/courseSchedule'
import { useRouter } from 'vue-router'

const router = useRouter()
const scheduleList = ref([])

onMounted(() => {
  loadScheduleList()
})

const loadScheduleList = async () => {
  try {
    console.log('开始请求课程安排列表...')
    const res = await courseScheduleApi.getList()
    console.log('API 响应:', res)
    if (res.code === 1 || res.code === 200) {
      console.log('返回的数据:', res.data)
      console.log('数据长度:', res.data ? res.data.length : 0)
      scheduleList.value = res.data || []
      ElMessage.success(`成功加载 ${res.data ? res.data.length : 0} 条课程安排`)
    } else {
      console.error('API 返回错误:', res)
      console.error('错误代码:', res.code)
      console.error('错误消息:', res.msg)
      console.error('完整响应:', JSON.stringify(res, null, 2))
      ElMessage.error(res.msg || '获取课程安排列表失败')
    }
  } catch (error) {
    console.error('请求异常详情:', error)
    console.error('错误类型:', error.name)
    console.error('错误消息:', error.message)
    console.error('响应状态:', error.response?.status)
    console.error('响应数据:', error.response?.data)
    ElMessage.error(`获取课程安排列表失败: ${error.message}`)
  }
}

const handleAdd = () => {
  router.push('/schedule/add')
}

const handleEdit = (row) => {
  router.push(`/schedule/edit/${row.id}`)
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这个课程安排吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    const res = await courseScheduleApi.delete(row.id)
    if (res.code === 1) {
      ElMessage.success('删除成功')
      loadScheduleList()
    } else {
      ElMessage.error(res.msg || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除课程安排失败:', error)
      ElMessage.error('删除失败')
    }
  }
}
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>