import request from '@/utils/request'

// 教练管理API
export const coachApi = {
  // 获取教练列表
  getList() {
    return request.get('/coach/list')
  },

  // 根据ID获取教练
  getById(id) {
    return request.get(`/coach/${id}`)
  },

  // 根据教练号获取教练
  getByCoachNo(coachNo) {
    return request.get(`/coach/no/${coachNo}`)
  },

  // 根据用户ID获取教练
  getByUserId(userId) {
    return request.get(`/coach/user/${userId}`)
  },

  // 根据状态获取教练列表
  getByStatus(status) {
    return request.get(`/coach/status/${status}`)
  },

  // 添加教练
  add(coach) {
    return request.post('/coach/add', coach)
  },

  // 更新教练
  update(coach) {
    return request.put('/coach/update', coach)
  },

  // 删除教练
  delete(id) {
    return request.delete(`/coach/${id}`)
  },

  // 生成教练号
  generateCoachNo() {
    return request.get('/coach/generate-no')
  }
}
