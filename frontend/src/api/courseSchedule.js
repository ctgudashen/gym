import request from '@/utils/request'

// 课程安排管理API
export const courseScheduleApi = {
  // 获取课程安排列表
  getList() {
    console.log('API: 发送请求到 /course-schedule/list')
    return request.get('/course-schedule/list')
  },

  // 根据ID获取课程安排
  getById(id) {
    return request.get(`/course-schedule/${id}`)
  },

  // 根据课程ID获取课程安排列表
  getByCourseId(courseId) {
    return request.get(`/course-schedule/course/${courseId}`)
  },

  // 根据教练ID获取课程安排列表
  getByCoachId(coachId) {
    return request.get(`/course-schedule/coach/${coachId}`)
  },

  // 根据状态获取课程安排列表
  getByStatus(status) {
    return request.get(`/course-schedule/status/${status}`)
  },

  // 添加课程安排
  add(courseSchedule) {
    return request.post('/course-schedule/add', courseSchedule)
  },

  // 更新课程安排
  update(courseSchedule) {
    return request.put('/course-schedule/update', courseSchedule)
  },

  // 删除课程安排
  delete(id) {
    return request.delete(`/course-schedule/${id}`)
  }
}
