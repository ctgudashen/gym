<template>
  <div class="course-list">
    <!-- 搜索栏 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="课程名称">
          <el-input v-model="searchForm.courseName" placeholder="请输入课程名称" clearable />
        </el-form-item>
        <el-form-item label="课程分类">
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
            <el-option label="启用" value="ACTIVE" />
            <el-option label="禁用" value="INACTIVE" />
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
          添加课程
        </el-button>
        
      </div>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card">
      <el-table
        v-loading="loading"
        :data="courseList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="courseName" label="课程名称" width="150" />
         <el-table-column prop="categoryId" label="课程类型ID" width="120" />
        <el-table-column prop="description" label="课程描述" min-width="200" show-overflow-tooltip />
        <el-table-column prop="duration" label="时长(分钟)" width="100" />
        <el-table-column prop="price" label="价格" width="100">
          <template #default="{ row }">
            ¥{{ row.price }}
          </template>
        </el-table-column>
         <el-table-column prop="difficultyLevel" label="难度等级" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusLabel(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" width="120">
          <template #default="{ row }">
            <el-popconfirm
              title="确认删除该课程吗？"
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

    <!-- 课程表单对话框 -->
    <el-dialog
      v-model="dialogVisible"
      title="添加课程"
      width="600px"
    >
      <course-form
        ref="courseFormRef"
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
import { courseApi } from '@/api/course'
import CourseForm from './CourseForm.vue'

// 数据定义
const loading = ref(false)
const courseList = ref([])
const categoryList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const courseFormRef = ref(null)
const formData = ref({})

const searchForm = ref({
  courseName: '',
  categoryId: '',
  status: ''
})

// 生命周期钩子
onMounted(() => {
  loadCourses()
  loadCategories()
})

// 方法定义
const loadCourses = async () => {
  try {
    loading.value = true
    const hasName = searchForm.value.courseName && searchForm.value.courseName.trim() !== ''
    const hasStatus = !!searchForm.value.status
    const hasCategory = !!searchForm.value.categoryId

    let res
    if (hasName) {
      res = await courseApi.getByCourseName(searchForm.value.courseName.trim())
    } else if (hasStatus) {
      res = await courseApi.getByStatus(searchForm.value.status)
    } else if (hasCategory) {
      res = await courseApi.getByCategoryId(searchForm.value.categoryId)
    } else {
      res = await courseApi.getList()
    }

    const data = Array.isArray(res.data) ? res.data : []
    if (!Array.isArray(res.data) && hasName) {
      // 兼容后端返回字符串 "未找到相关课程"
      courseList.value = []
    } else {
      courseList.value = data
    }
    total.value = courseList.value.length
  } catch (error) {
    console.error('Failed to load courses:', error)
    ElMessage.error('加载课程列表失败')
  } finally {
    loading.value = false
  }
}

const loadCategories = async () => {
  try {
    // TODO: 加载课程分类列表
    categoryList.value = [
      { id: 1, name: '力量训练' },
      { id: 2, name: '有氧运动' },
      { id: 3, name: '瑜伽' },
      { id: 4, name: '游泳' }
    ]
  } catch (error) {
    console.error('Failed to load categories:', error)
  }
}

const handleSearch = () => {
  currentPage.value = 1
  loadCourses()
}

const resetSearch = () => {
  searchForm.value = {
    courseName: '',
    categoryId: '',
    status: ''
  }
  handleSearch()
}

const handleSizeChange = (val) => {
  pageSize.value = val
  loadCourses()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  loadCourses()
}

const handleAdd = () => {
  formData.value = {}
  dialogVisible.value = true
}

const handleSubmit = async (data) => {
  try {
    await courseApi.add(data)
    ElMessage.success('添加成功')
    dialogVisible.value = false
    loadCourses()
  } catch (error) {
    console.error('Failed to submit course:', error)
    ElMessage.error('操作失败')
  }
}

const handleDelete = async (id) => {
  try {
    await courseApi.delete(id)
    ElMessage.success('删除成功')
    loadCourses()
  } catch (error) {
    console.error('Failed to delete course:', error)
    ElMessage.error('删除失败')
  }
}

// 移除编辑/状态切换/导出等依赖后端更新接口的功能

// 工具方法
const getStatusType = (status) => {
  const types = {
    'ACTIVE': 'success',
    'INACTIVE': 'danger'
  }
  return types[status] || 'info'
}

const getStatusLabel = (status) => {
  const labels = {
    'ACTIVE': '启用',
    'INACTIVE': '禁用'
  }
  return labels[status] || status
}
</script>

<style scoped>
.course-list {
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