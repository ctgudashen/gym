<template>
  <div class="dashboard">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon member-icon">
              <el-icon><User /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ stats.memberCount }}</div>
              <div class="stats-label">会员总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon coach-icon">
              <el-icon><Avatar /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ stats.coachCount }}</div>
              <div class="stats-label">教练总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon course-icon">
              <el-icon><Calendar /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ stats.courseCount }}</div>
              <div class="stats-label">课程总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stats-card">
          <div class="stats-content">
            <div class="stats-icon equipment-icon">
              <el-icon><Box /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ stats.equipmentCount }}</div>
              <div class="stats-label">器材总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <el-card class="chart-card">
          <template #header>
            <div class="card-header">
              <span>今日预约统计</span>
            </div>
          </template>
          <div class="chart-container">
            <div class="chart-placeholder">
              <el-icon><PieChart /></el-icon>
              <p>预约统计图表</p>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="chart-card">
          <template #header>
            <div class="card-header">
              <span>会员增长趋势</span>
            </div>
          </template>
          <div class="chart-container">
            <div class="chart-placeholder">
              <el-icon><TrendCharts /></el-icon>
              <p>增长趋势图表</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 最近活动 -->
    <el-row :gutter="20" class="activity-row">
      <el-col :span="12">
        <el-card class="activity-card">
          <template #header>
            <div class="card-header">
              <span>今日课程安排</span>
            </div>
          </template>
          <div class="activity-list">
            <div v-for="schedule in todaySchedules" :key="schedule.id" class="activity-item">
              <div class="activity-time">{{ schedule.startTime }} - {{ schedule.endTime }}</div>
              <div class="activity-content">
                <div class="activity-title">{{ schedule.courseName }}</div>
                <div class="activity-desc">教练: {{ schedule.coachName }} | 教室: {{ schedule.roomName }}</div>
              </div>
              <div class="activity-status">
                <el-tag :type="schedule.status === 'ACTIVE' ? 'success' : 'info'">
                  {{ schedule.status === 'ACTIVE' ? '进行中' : '已结束' }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="activity-card">
          <template #header>
            <div class="card-header">
              <span>最新会员</span>
            </div>
          </template>
          <div class="activity-list">
            <div v-for="member in recentMembers" :key="member.id" class="activity-item">
              <div class="activity-avatar">
                <el-avatar :size="40" icon="UserFilled" />
              </div>
              <div class="activity-content">
                <div class="activity-title">{{ member.name }}</div>
                <div class="activity-desc">会员号: {{ member.memberNo }} | 等级: {{ member.memberLevel }}</div>
              </div>
              <div class="activity-time">{{ formatDate(member.registrationDate) }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { memberApi } from '@/api/member'
import { coachApi } from '@/api/coach'
import { courseApi } from '@/api/course'
import { equipmentApi } from '@/api/equipment'

// 统计数据
const stats = ref({
  memberCount: 0,
  coachCount: 0,
  courseCount: 0,
  equipmentCount: 0
})

// 今日课程安排
const todaySchedules = ref([])

// 最新会员
const recentMembers = ref([])

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN')
}

// 获取统计数据
const fetchStats = async () => {
  try {
    // 并行获取各项统计数据
    const [memberRes, coachRes, courseRes, equipmentRes] = await Promise.all([
      memberApi.getList(),
      coachApi.getList(),
      courseApi.getList(),
      equipmentApi.getList()
    ])
    
    stats.value = {
      memberCount: memberRes.data ? memberRes.data.length : 0,
      coachCount: coachRes.data ? coachRes.data.length : 0,
      courseCount: courseRes.data ? courseRes.data.length : 0,
      equipmentCount: equipmentRes.data ? equipmentRes.data.length : 0
    }
  } catch (error) {
    console.error('获取统计数据失败:', error)
  }
}

// 获取今日课程安排
const fetchTodaySchedules = async () => {
  try {
    // 模拟数据
    todaySchedules.value = [
      {
        id: 1,
        courseName: '瑜伽基础',
        coachName: '张教练',
        roomName: '瑜伽室A',
        startTime: '09:00',
        endTime: '10:00',
        status: 'ACTIVE'
      },
      {
        id: 2,
        courseName: '力量训练',
        coachName: '李教练',
        roomName: '器械区',
        startTime: '10:30',
        endTime: '11:30',
        status: 'ACTIVE'
      },
      {
        id: 3,
        courseName: '有氧运动',
        coachName: '王教练',
        roomName: '有氧区',
        startTime: '14:00',
        endTime: '15:00',
        status: 'INACTIVE'
      }
    ]
  } catch (error) {
    console.error('获取今日课程安排失败:', error)
  }
}

// 获取最新会员
const fetchRecentMembers = async () => {
  try {
    const res = await memberApi.getList()
    if (res.data) {
      // 取最新的5个会员
      recentMembers.value = res.data.slice(0, 5).map(member => ({
        id: member.id,
        name: member.name,
        memberNo: member.memberNo,
        memberLevel: member.memberLevel,
        registrationDate: member.joinDate
      }))
    }
  } catch (error) {
    console.error('获取最新会员失败:', error)
  }
}

onMounted(() => {
  fetchStats()
  fetchTodaySchedules()
  fetchRecentMembers()
})
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.stats-row {
  margin-bottom: 20px;
}

.stats-card {
  height: 120px;
}

.stats-content {
  display: flex;
  align-items: center;
  height: 100%;
}

.stats-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
  font-size: 24px;
  color: white;
}

.member-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.coach-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.course-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.equipment-icon {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stats-info {
  flex: 1;
}

.stats-number {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.stats-label {
  font-size: 14px;
  color: #666;
}

.chart-row {
  margin-bottom: 20px;
}

.chart-card {
  height: 300px;
}

.card-header {
  font-weight: bold;
  color: #333;
}

.chart-container {
  height: 250px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.chart-placeholder {
  text-align: center;
  color: #999;
}

.chart-placeholder .el-icon {
  font-size: 48px;
  margin-bottom: 10px;
}

.activity-row {
  margin-bottom: 20px;
}

.activity-card {
  height: 400px;
}

.activity-list {
  height: 320px;
  overflow-y: auto;
}

.activity-item {
  display: flex;
  align-items: center;
  padding: 15px 0;
  border-bottom: 1px solid #f0f0f0;
}

.activity-item:last-child {
  border-bottom: none;
}

.activity-time {
  width: 80px;
  font-size: 12px;
  color: #999;
}

.activity-avatar {
  margin-right: 15px;
}

.activity-content {
  flex: 1;
  margin-right: 15px;
}

.activity-title {
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.activity-desc {
  font-size: 12px;
  color: #666;
}

.activity-status {
  margin-left: auto;
}
</style> 