import request from '@/utils/request'

// 课程类型 API
export const courseCategoryApi = {
  // 分页查询
  page(params) {
    return request.get('/course-category/page', { params })
  },

  // 详情
  getById(id) {
    return request.get(`/course-category/${id}`)
  },

  // 新增
  add(data) {
    return request.post('/course-category', data)
  },

  // 更新
  update(data) {
    return request.put('/course-category', data)
  },

  // 删除
  delete(id) {
    return request.delete(`/course-category/${id}`)
  }
}


