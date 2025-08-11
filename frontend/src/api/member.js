import request from '@/utils/request'

// 会员管理API
export const memberApi = {
  // 获取会员列表
  getList() {
    return request.get('/member/list')
  },

  // 分页查询
  getPage(params) {
    // params: { memberNo, memberLevel, status, pageNum, pageSize }
    return request.get('/member/page', { params })
  },

  // 根据ID获取会员
  getById(id) {
    return request.get(`/member/${id}`)
  },

  // 根据会员号获取会员
  getByMemberNo(memberNo) {
    return request.get(`/member/no/${memberNo}`)
  },

  // 根据用户ID获取会员
  getByUserId(userId) {
    return request.get(`/member/user/${userId}`)
  },

  // 根据状态获取会员列表
  getByStatus(status) {
    return request.get(`/member/status/${status}`)
  },

  // 添加会员
  add(member) {
    return request.post('/member/add', member)
  },

  // 更新会员
  update(member) {
    return request.put('/member/update', member)
  },

  // 删除会员
  delete(id) {
    return request.delete(`/member/${id}`)
  },

  // 生成会员号
  generateMemberNo() {
    return request.get('/member/generate-no')
  }
}
