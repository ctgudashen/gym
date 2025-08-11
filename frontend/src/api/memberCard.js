import request from '@/utils/request'

// 会员卡管理API
export const memberCardApi = {
  // 分页查询（可选）
  page(params) {
    return request.get('/member-card/page', { params })
  },
  // 获取会员卡列表
  getList() {
    return request.get('/member-card/list')
  },

  // 根据ID获取会员卡
  getById(id) {
    return request.get(`/member-card/${id}`)
  },

  // 根据会员ID获取会员卡
  getByMemberId(memberId) {
    return request.get(`/member-card/member/${memberId}`)
  },

  // 根据卡号获取会员卡
  getByCardNo(cardNo) {
    return request.get(`/member-card/no/${cardNo}`)
  },

  // 根据状态获取会员卡列表
  getByStatus(status) {
    return request.get(`/member-card/status/${status}`)
  },

  // 添加会员卡
  add(memberCard) {
    return request.post('/member-card/add', memberCard)
  },

  // 更新会员卡
  update(memberCard) {
    return request.put('/member-card/update', memberCard)
  },

  // 删除会员卡
  delete(id) {
    return request.delete(`/member-card/${id}`)
  },

  // 生成卡号
  generateCardNo() {
    return request.get('/member-card/generate-no')
  },

  // 充值
  recharge(id, amount) {
    return request.post(`/member-card/${id}/recharge`, null, {
      params: { amount }
    })
  },

  // 消费
  consume(id, amount) {
    return request.post(`/member-card/${id}/consume`, null, { params: { amount } })
  },

  // 挂失
  reportLoss(id) {
    return request.put(`/member-card/${id}/report-loss`)
  },

  // 解挂
  unblock(id) {
    return request.put(`/member-card/${id}/unblock`)
  }
}
