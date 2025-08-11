<template>
  <div class="member-list">
    <!-- 搜索栏 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="会员号">
          <el-input v-model="searchForm.memberNo" placeholder="请输入会员号" clearable />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="searchForm.name" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="searchForm.phone" placeholder="请输入手机号" clearable />
        </el-form-item>
        <el-form-item label="会员等级">
          <el-select v-model="searchForm.memberLevel" placeholder="请选择等级" clearable>
            <el-option label="青铜" value="BRONZE" />
            <el-option label="白银" value="SILVER" />
            <el-option label="黄金" value="GOLD" />
            <el-option label="钻石" value="DIAMOND" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="活跃" value="ACTIVE" />
            <el-option label="暂停" value="SUSPENDED" />
            <el-option label="过期" value="EXPIRED" />
          </el-select>
        </el-form-item>
        <el-form-item label="加入日期">
          <el-date-picker v-model="searchForm.joinRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="到期日期">
          <el-date-picker v-model="searchForm.expireRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" value-format="YYYY-MM-DD" />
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
          添加会员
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
        :data="memberList"
        stripe
        style="width: 100%"
      >
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="memberNo" label="会员号" width="120" />
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="phone" label="手机号" width="120" />
        <el-table-column prop="memberLevel" label="会员等级" width="100">
          <template #default="{ row }">
            <el-tag :type="getMemberLevelType(row.memberLevel)">
              {{ getMemberLevelLabel(row.memberLevel) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusLabel(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="joinDate" label="加入日期" width="180" />
        <el-table-column prop="expireDate" label="到期日期" width="180" />
        <el-table-column label="操作" fixed="right" width="200">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="success" link @click="handleRenewal(row)">续费</el-button>
            <el-popconfirm
              title="确认删除该会员吗？"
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

    <!-- 会员表单对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogType === 'add' ? '添加会员' : '编辑会员'"
      width="500px"
    >
      <member-form
        ref="memberFormRef"
        :form-data="formData"
        @submit="handleSubmit"
        @cancel="dialogVisible = false"
      />
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { memberApi } from '@/api/member'
import MemberForm from './MemberForm.vue'

// 数据定义
const loading = ref(false)
const memberList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const dialogType = ref('add')
const memberFormRef = ref(null)
const formData = ref({})

const searchForm = ref({
  memberNo: '',
  name: '',
  phone: '',
  memberLevel: '',
  status: '',
  joinRange: [],
  expireRange: []
})

// 生命周期钩子
onMounted(() => {
  loadMembers()
})

// 方法定义
const loadMembers = async () => {
  try {
    loading.value = true
    const params = {
      memberNo: searchForm.value.memberNo || undefined,
      name: searchForm.value.name || undefined,
      phone: searchForm.value.phone || undefined,
      memberLevel: searchForm.value.memberLevel || undefined,
      status: searchForm.value.status || undefined,
      joinStart: Array.isArray(searchForm.value.joinRange) && searchForm.value.joinRange.length ? searchForm.value.joinRange[0] : undefined,
      joinEnd: Array.isArray(searchForm.value.joinRange) && searchForm.value.joinRange.length ? searchForm.value.joinRange[1] : undefined,
      expireStart: Array.isArray(searchForm.value.expireRange) && searchForm.value.expireRange.length ? searchForm.value.expireRange[0] : undefined,
      expireEnd: Array.isArray(searchForm.value.expireRange) && searchForm.value.expireRange.length ? searchForm.value.expireRange[1] : undefined,
      pageNum: currentPage.value,
      pageSize: pageSize.value
    }
    const res = await memberApi.getPage(params)
    const page = res.data || { total: 0, records: [] }
    memberList.value = page.records || []
    total.value = page.total || 0
  } catch (error) {
    console.error('Failed to load members:', error)
    ElMessage.error('加载会员列表失败')
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  currentPage.value = 1
  loadMembers()
}

const resetSearch = () => {
  searchForm.value = {
    memberNo: '',
    name: '',
    phone: '',
    memberLevel: '',
    status: '',
    joinRange: [],
    expireRange: []
  }
  handleSearch()
}

const handleSizeChange = (val) => {
  pageSize.value = val
  loadMembers()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  loadMembers()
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
      await memberApi.add(data)
      ElMessage.success('添加成功')
    } else {
      await memberApi.update(data)
      ElMessage.success('更新成功')
    }
    dialogVisible.value = false
    loadMembers()
  } catch (error) {
    console.error('Failed to submit member:', error)
    ElMessage.error('操作失败')
  }
}

const handleDelete = async (id) => {
  try {
    await memberApi.delete(id)
    ElMessage.success('删除成功')
    loadMembers()
  } catch (error) {
    console.error('Failed to delete member:', error)
    ElMessage.error('删除失败')
  }
}

const handleRenewal = (row) => {
  // TODO: 实现续费功能
  ElMessage.info('续费功能开发中')
}

// 工具方法
const getMemberLevelType = (level) => {
  const types = {
    'BRONZE': 'info',
    'SILVER': '',
    'GOLD': 'warning',
    'DIAMOND': 'success'
  }
  return types[level] || 'info'
}

const getMemberLevelLabel = (level) => {
  const labels = {
    'BRONZE': '青铜',
    'SILVER': '白银',
    'GOLD': '黄金',
    'DIAMOND': '钻石'
  }
  return labels[level] || level
}

const getStatusType = (status) => {
  const types = {
    'ACTIVE': 'success',
    'SUSPENDED': 'warning',
    'EXPIRED': 'danger'
  }
  return types[status] || 'info'
}

const getStatusLabel = (status) => {
  const labels = {
    'ACTIVE': '活跃',
    'SUSPENDED': '暂停',
    'EXPIRED': '过期'
  }
  return labels[status] || status
}
</script>

<style scoped>
.member-list {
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
