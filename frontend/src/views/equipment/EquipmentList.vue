<template>
  <div class="equipment-list">
    <!-- 搜索栏 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="器材号">
          <el-input v-model="searchForm.equipmentNo" placeholder="请输入器材号" clearable />
        </el-form-item>
        <el-form-item label="器材名称">
          <el-input v-model="searchForm.name" placeholder="请输入器材名称" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="searchForm.categoryId" placeholder="请选择分类" clearable>
            <el-option
              v-for="category in categoryList"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="正常" value="NORMAL" />
            <el-option label="维修中" value="MAINTENANCE" />
            <el-option label="报废" value="SCRAPPED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 操作栏 -->
    <el-card class="action-card">
      <div class="action-bar">
        <el-button type="primary" @click="handleAdd">
          <el-icon><Plus /></el-icon>
          添加器材
        </el-button>
        <el-button type="success" @click="handleExport">
          <el-icon><Download /></el-icon>
          导出数据
        </el-button>
      </div>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card">
      <el-table
        v-loading="loading"
        :data="equipmentList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="equipmentNo" label="器材号" width="120" />
        <el-table-column prop="name" label="器材名称" width="150" />
        <el-table-column prop="categoryName" label="分类" width="120" />
        <el-table-column prop="brand" label="品牌" width="120" />
        <el-table-column prop="model" label="型号" width="120" />
        <el-table-column prop="location" label="位置" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusLabel(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="purchaseDate" label="购买日期" width="120" />
        <el-table-column prop="lastMaintenanceDate" label="最后维护" width="120" />
        <el-table-column label="操作" fixed="right" width="200">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="warning" link @click="handleMaintenance(row)">维护</el-button>
            <el-popconfirm
              title="确认删除该器材吗？"
              @confirm="handleDelete(row.id)"
            >
              <template #reference>
                <el-button type="danger" link>删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 器材表单对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogType === 'add' ? '添加器材' : '编辑器材'"
      width="600px"
    >
      <equipment-form
        ref="equipmentFormRef"
        :form-data="formData"
        :category-list="categoryList"
        @submit="handleSubmit"
        @cancel="dialogVisible = false"
      />
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { equipmentApi } from '@/api/equipment'
import EquipmentForm from './EquipmentForm.vue'

// 数据定义
const loading = ref(false)
const equipmentList = ref([])
const categoryList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const dialogType = ref('add')
const equipmentFormRef = ref(null)
const formData = ref({})

const searchForm = ref({
  equipmentNo: '',
  name: '',
  categoryId: '',
  status: ''
})

// 生命周期钩子
onMounted(() => {
  loadEquipments()
  loadCategories()
})

// 方法定义
const loadEquipments = async () => {
  try {
    loading.value = true
    const res = await equipmentApi.getList()
    equipmentList.value = res.data || []
    total.value = res.data ? res.data.length : 0
  } catch (error) {
    console.error('Failed to load equipments:', error)
    ElMessage.error('加载器材列表失败')
  } finally {
    loading.value = false
  }
}

const loadCategories = async () => {
  try {
    // TODO: 加载器材分类列表
    categoryList.value = [
      { id: 1, name: '力量器械' },
      { id: 2, name: '有氧器械' },
      { id: 3, name: '瑜伽用品' },
      { id: 4, name: '游泳用品' }
    ]
  } catch (error) {
    console.error('Failed to load categories:', error)
  }
}

const handleSearch = () => {
  currentPage.value = 1
  loadEquipments()
}

const resetSearch = () => {
  searchForm.value = {
    equipmentNo: '',
    name: '',
    categoryId: '',
    status: ''
  }
  handleSearch()
}

const handleSizeChange = (val) => {
  pageSize.value = val
  loadEquipments()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  loadEquipments()
}

const handleAdd = () => {
  dialogType.value = 'add'
  formData.value = {}
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogType.value = 'edit'
  formData.value = { ...row }
  dialogVisible.value = true
}

const handleSubmit = async (data) => {
  try {
    if (dialogType.value === 'add') {
      await equipmentApi.add(data)
      ElMessage.success('添加成功')
    } else {
      await equipmentApi.update(data)
      ElMessage.success('更新成功')
    }
    dialogVisible.value = false
    loadEquipments()
  } catch (error) {
    console.error('Failed to submit equipment:', error)
    ElMessage.error('操作失败')
  }
}

const handleDelete = async (id) => {
  try {
    await equipmentApi.delete(id)
    ElMessage.success('删除成功')
    loadEquipments()
  } catch (error) {
    console.error('Failed to delete equipment:', error)
    ElMessage.error('删除失败')
  }
}

const handleMaintenance = (row) => {
  // TODO: 实现维护功能
  ElMessage.info('维护功能开发中')
}

const handleExport = () => {
  ElMessage.info('导出功能开发中')
}

// 工具方法
const getStatusType = (status) => {
  const types = {
    'NORMAL': 'success',
    'MAINTENANCE': 'warning',
    'SCRAPPED': 'danger'
  }
  return types[status] || 'info'
}

const getStatusLabel = (status) => {
  const labels = {
    'NORMAL': '正常',
    'MAINTENANCE': '维修中',
    'SCRAPPED': '报废'
  }
  return labels[status] || status
}
</script>

<style scoped>
.equipment-list {
  padding: 20px;
}

.search-card,
.action-card,
.table-card {
  margin-bottom: 20px;
}

.action-bar {
  margin-bottom: 10px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
