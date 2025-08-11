<template>
  <div class="coach-list">
    <!-- 搜索栏 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="教练号">
          <el-input v-model="searchForm.coachNo" placeholder="请输入教练号" clearable />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="searchForm.name" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="在职" value="ACTIVE" />
            <el-option label="离职" value="INACTIVE" />
            <el-option label="请假" value="ON_LEAVE" />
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
          添加教练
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
        :data="coachList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="coachNo" label="教练号" width="120" />
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="phone" label="手机号" width="120" />
        <el-table-column prop="email" label="邮箱" width="180" />
        <el-table-column prop="specialty" label="专长" width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusLabel(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="hireDate" label="入职日期" width="180" />
        <el-table-column label="操作" fixed="right" width="200">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="success" link @click="handleViewSchedule(row)">课程安排</el-button>
            <el-popconfirm
              title="确认删除该教练吗？"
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

    <!-- 教练表单对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogType === 'add' ? '添加教练' : '编辑教练'"
      width="500px"
    >
      <coach-form
        ref="coachFormRef"
        :form-data="formData"
        @submit="handleSubmit"
        @cancel="dialogVisible = false"
      />
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { coachApi } from '@/api/coach'
import CoachForm from './CoachForm.vue'

// 数据定义
const loading = ref(false)
const coachList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const dialogType = ref('add')
const coachFormRef = ref(null)
const formData = ref({})

const searchForm = ref({
  coachNo: '',
  name: '',
  status: ''
})

// 生命周期钩子
onMounted(() => {
  loadCoaches()
})

// 方法定义
const loadCoaches = async () => {
  try {
    loading.value = true
    const res = await coachApi.getList()
    coachList.value = res.data || []
    total.value = res.data ? res.data.length : 0
  } catch (error) {
    console.error('Failed to load coaches:', error)
    ElMessage.error('加载教练列表失败')
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  currentPage.value = 1
  loadCoaches()
}

const resetSearch = () => {
  searchForm.value = {
    coachNo: '',
    name: '',
    status: ''
  }
  handleSearch()
}

const handleSizeChange = (val) => {
  pageSize.value = val
  loadCoaches()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  loadCoaches()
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
      await coachApi.add(data)
      ElMessage.success('添加成功')
    } else {
      await coachApi.update(data)
      ElMessage.success('更新成功')
    }
    dialogVisible.value = false
    loadCoaches()
  } catch (error) {
    console.error('Failed to submit coach:', error)
    ElMessage.error('操作失败')
  }
}

const handleDelete = async (id) => {
  try {
    await coachApi.delete(id)
    ElMessage.success('删除成功')
    loadCoaches()
  } catch (error) {
    console.error('Failed to delete coach:', error)
    ElMessage.error('删除失败')
  }
}

const handleViewSchedule = (row) => {
  // TODO: 跳转到教练课程安排页面
  ElMessage.info('课程安排功能开发中')
}

const handleExport = () => {
  ElMessage.info('导出功能开发中')
}

// 工具方法
const getStatusType = (status) => {
  const types = {
    'ACTIVE': 'success',
    'INACTIVE': 'danger',
    'ON_LEAVE': 'warning'
  }
  return types[status] || 'info'
}

const getStatusLabel = (status) => {
  const labels = {
    'ACTIVE': '在职',
    'INACTIVE': '离职',
    'ON_LEAVE': '请假'
  }
  return labels[status] || status
}
</script>

<style scoped>
.coach-list {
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