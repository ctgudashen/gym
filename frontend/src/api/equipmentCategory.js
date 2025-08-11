import request from '@/utils/request'

export const equipmentCategoryApi = {
  page(params) {
    return request.get('/equipment-category/page', { params })
  },
  add(data) {
    return request.post('/equipment-category', data)
  },
  update(data) {
    return request.put('/equipment-category', data)
  },
  delete(id) {
    return request.delete(`/equipment-category/${id}`)
  }
}


