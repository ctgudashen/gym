import request from '@/utils/request'

// 课程预约管理API
export const courseBookingApi = {
  // 获取预约列表
  getList() {
    return request.get('/course-booking/list')
  },
  
  // 确认预约
  confirm(id) {
    return request.put(`/course-booking/${id}/confirm`)
  },
  
  // 取消预约
  cancel(id) {
    return request.put(`/course-booking/${id}/cancel`)
  },
  
  // 删除预约
  delete(id) {
    return request.delete(`/course-booking/${id}`)
  }
}
