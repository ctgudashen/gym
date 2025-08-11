import request from '@/utils/request'

// 器材管理API
export const equipmentApi = {
  // 获取器材列表
  getList() {
    return request.get('/equipment/list')
  },

  // 根据ID获取器材
  getById(id) {
    return request.get(`/equipment/${id}`)
  },

  // 根据器材号获取器材
  getByEquipmentNo(equipmentNo) {
    return request.get(`/equipment/no/${equipmentNo}`)
  },

  // 根据分类ID获取器材列表
  getByCategoryId(categoryId) {
    return request.get(`/equipment/category/${categoryId}`)
  },

  // 根据状态获取器材列表
  getByStatus(status) {
    return request.get(`/equipment/status/${status}`)
  },

  // 根据位置获取器材列表
  getByLocation(location) {
    return request.get(`/equipment/location/${location}`)
  },

  // 添加器材
  add(equipment) {
    return request.post('/equipment/add', equipment)
  },

  // 更新器材
  update(equipment) {
    return request.put('/equipment/update', equipment)
  },

  // 删除器材
  delete(id) {
    return request.delete(`/equipment/${id}`)
  },

  // 生成器材号
  generateEquipmentNo() {
    return request.get('/equipment/generate-no')
  }
}
