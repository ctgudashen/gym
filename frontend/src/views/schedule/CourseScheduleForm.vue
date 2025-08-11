<template>
  <div class="course-schedule-form">
    <div class="page-header">
      <h2>{{ isEdit ? '编辑课程安排' : '添加课程安排' }}</h2>
      <el-button @click="$router.back()">返回</el-button>
    </div>

    <el-card>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" @change="handleCourseChange">
                <el-option 
                  v-for="course in courseList" 
                  :key="course.id" 
                  :label="course.courseName" 
                  :value="course.id" 
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="教练" prop="coachId">
              <el-select v-model="form.coachId" placeholder="请选择教练" @change="handleCoachChange">
                <el-option 
                  v-for="coach in coachList" 
                  :key="coach.id" 
                  :label="coach.name" 
                  :value="coach.id" 
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="安排日期" prop="scheduledDate">
              <el-date-picker 
                v-model="form.scheduledDate" 
                type="date" 
                placeholder="选择安排日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                :disabled-date="disabledDate"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="教室名称" prop="roomName">
              <el-input v-model="form.roomName" placeholder="请输入教室名称" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始时间" prop="startTime">
              <el-time-picker 
                v-model="form.startTime" 
                placeholder="选择开始时间"
                format="HH:mm"
                value-format="HH:mm"
                :disabled-hours="disabledHours"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间" prop="endTime">
              <el-time-picker 
                v-model="form.endTime" 
                placeholder="选择结束时间"
                format="HH:mm"
                value-format="HH:mm"
                :disabled-hours="disabledEndHours"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="最大参与人数" prop="maxParticipants">
              <el-input-number 
                v-model="form.maxParticipants" 
                :min="1" 
                :max="100"
                placeholder="请输入最大参与人数"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option label="已安排" value="SCHEDULED" />
                <el-option label="进行中" value="ONGOING" />
                <el-option label="已完成" value="COMPLETED" />
                <el-option label="已取消" value="CANCELLED" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="课程信息" v-if="selectedCourse">
          <el-descriptions :column="3" border>
            <el-descriptions-item label="课程名称">{{ selectedCourse.courseName }}</el-descriptions-item>
            <el-descriptions-item label="课程时长">{{ selectedCourse.duration }}分钟</el-descriptions-item>
            <el-descriptions-item label="难度等级">{{ getDifficultyText(selectedCourse.difficultyLevel) }}</el-descriptions-item>
            <el-descriptions-item label="课程价格">¥{{ selectedCourse.price }}</el-descriptions-item>
            <el-descriptions-item label="课程描述" :span="2">{{ selectedCourse.description }}</el-descriptions-item>
          </el-descriptions>
        </el-form-item>

        <el-form-item label="教练信息" v-if="selectedCoach">
            <el-descriptions :column="3" border>
            <el-descriptions-item label="教练姓名">{{ selectedCoach.name }}</el-descriptions-item>
            <el-descriptions-item label="教练编号">{{ selectedCoach.coachNo }}</el-descriptions-item>
            <el-descriptions-item label="工作经验">{{ selectedCoach.experienceYears }}年</el-descriptions-item>
            <el-descriptions-item label="专业技能">{{ selectedCoach.specialty }}</el-descriptions-item>
            <el-descriptions-item label="评分">{{ selectedCoach.rating }}分</el-descriptions-item>
            <el-descriptions-item label="课时费">¥{{ selectedCoach.hourlyRate }}/小时</el-descriptions-item>
          </el-descriptions>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="submitForm" :loading="submitting">
            {{ isEdit ? '更新' : '添加' }}
          </el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { courseApi } from '@/api/course'
import { coachApi } from '@/api/coach'
import { courseScheduleApi } from '@/api/courseSchedule'

const route = useRoute()
const router = useRouter()

// 响应式数据
const submitting = ref(false)
const formRef = ref()
const courseList = ref([])
const coachList = ref([])
const selectedCourse = ref(null)
const selectedCoach = ref(null)

// 表单数据
const form = reactive({
  id: null,
  courseId: '',
  coachId: '',
  roomName: '',
  scheduledDate: '',
  startTime: '',
  endTime: '',
  maxParticipants: 1,
  status: 'SCHEDULED'
})

// 表单验证规则
const rules = {
  courseId: [
    { required: true, message: '请选择课程', trigger: 'change' }
  ],
  coachId: [
    { required: true, message: '请选择教练', trigger: 'change' }
  ],
  scheduledDate: [
    { required: true, message: '请选择安排日期', trigger: 'change' }
  ],
  startTime: [
    { required: true, message: '请选择开始时间', trigger: 'change' }
  ],
  endTime: [
    { required: true, message: '请选择结束时间', trigger: 'change' }
  ],
  maxParticipants: [
    { required: true, message: '请输入最大参与人数', trigger: 'blur' },
    { type: 'number', min: 1, message: '参与人数必须大于0', trigger: 'blur' }
  ],
  status: [
    { required: true, message: '请选择状态', trigger: 'change' }
  ]
}

// 计算属性
const isEdit = computed(() => !!route.params.id)

// 获取课程列表
const getCourseList = async () => {
  try {
    const response = await courseApi.getList()
    courseList.value = response.data || []
  } catch (error) {
    ElMessage.error('获取课程列表失败')
  }
}

// 获取教练列表
const getCoachList = async () => {
  try {
    const response = await coachApi.getList()
    coachList.value = response.data || []
  } catch (error) {
    ElMessage.error('获取教练列表失败')
  }
}

// 获取课程安排详情
const getScheduleDetail = async (id) => {
  try {
    const response = await courseScheduleApi.getById(id)
    Object.assign(form, response.data)
    handleCourseChange(form.courseId)
    handleCoachChange(form.coachId)
  } catch (error) {
    ElMessage.error('获取课程安排详情失败')
  }
}

// 课程选择变化
const handleCourseChange = (courseId) => {
  if (courseId) {
    selectedCourse.value = courseList.value.find(course => course.id === courseId)
    if (selectedCourse.value) {
      form.maxParticipants = selectedCourse.value.maxParticipants || 1
    }
  } else {
    selectedCourse.value = null
  }
}

// 教练选择变化
const handleCoachChange = (coachId) => {
  if (coachId) {
    selectedCoach.value = coachList.value.find(coach => coach.id === coachId)
  } else {
    selectedCoach.value = null
  }
}

// 禁用日期（只能选择今天及以后的日期）
const disabledDate = (time) => {
  return time.getTime() < Date.now() - 8.64e7
}

// 禁用小时（营业时间 6:00-22:00）
const disabledHours = () => {
  const hours = []
  for (let i = 0; i < 6; i++) {
    hours.push(i)
  }
  for (let i = 22; i < 24; i++) {
    hours.push(i)
  }
  return hours
}

// 禁用分钟
const disabledMinutes = (hour) => {
  const minutes = []
  for (let i = 1; i < 60; i++) {
    if (i % 15 !== 0) {
      minutes.push(i)
    }
  }
  return minutes
}

// 禁用结束时间的小时
const disabledEndHours = () => {
  const hours = []
  for (let i = 0; i < 6; i++) {
    hours.push(i)
  }
  for (let i = 22; i < 24; i++) {
    hours.push(i)
  }
  return hours
}

// 禁用结束时间的分钟
const disabledEndMinutes = (hour) => {
  const minutes = []
  for (let i = 1; i < 60; i++) {
    if (i % 15 !== 0) {
      minutes.push(i)
    }
  }
  return minutes
}

// 提交表单
const submitForm = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    submitting.value = true
    
    // 验证时间逻辑
    if (form.startTime && form.endTime) {
      const startTime = new Date(`2000-01-01 ${form.startTime}`)
      const endTime = new Date(`2000-01-01 ${form.endTime}`)
      
      if (startTime >= endTime) {
        ElMessage.error('结束时间必须晚于开始时间')
        return
      }
      
      // 检查课程时长
      if (selectedCourse.value) {
        const duration = (endTime - startTime) / (1000 * 60) // 分钟
        if (Math.abs(duration - selectedCourse.value.duration) > 5) {
          ElMessage.warning(`课程时长建议为${selectedCourse.value.duration}分钟`)
        }
      }
    }
    
    if (isEdit.value) {
      await courseScheduleApi.update(form)
      ElMessage.success('更新成功')
    } else {
      await courseScheduleApi.add(form)
      ElMessage.success('添加成功')
    }
    
    router.back()
  } catch (error) {
    ElMessage.error('操作失败')
  } finally {
    submitting.value = false
  }
}

// 难度等级文本
const getDifficultyText = (level) => {
  const levelMap = {
    'BEGINNER': '初级',
    'INTERMEDIATE': '中级',
    'ADVANCED': '高级'
  }
  return levelMap[level] || level
}

// 初始化
onMounted(() => {
  getCourseList()
  getCoachList()
  
  if (isEdit.value) {
    getScheduleDetail(route.params.id)
  }
})
</script>

<style scoped>
.course-schedule-form {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
  color: #303133;
}
</style>
