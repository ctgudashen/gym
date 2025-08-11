import request from '@/utils/request'

// 课程管理API
export const courseApi = {
  // 获取课程列表
  getList() {
    return request.get('/course/list')
  },

  // 根据ID获取课程
  getById(id) {
    return request.get(`/course/${id}`)
  },

  // 根据课程名称获取课程
  getByCourseName(courseName) {
    return request.get('/course/name/search', { params: { courseName } })
  },

  // 根据分类ID获取课程列表
  getByCategoryId(categoryId) {
    return request.get(`/course/category/${categoryId}`)
  },

  // 根据状态获取课程列表
  getByStatus(status) {
    return request.get(`/course/status/${status}`)
  },

  // 添加课程
  add(course) {
    return request.post('/course/add', course)
  },

  // 更新课程
  update(course) {
    return request.put('/course/update', course)
  },

  // 删除课程
  delete(id) {
    return request.delete(`/course/${id}`)
  }
}
