<template>
  <div class="member-card-list">
    <div class="page-header">
      <h2>会员卡管理</h2>
      <el-button type="primary" @click="showAddDialog">添加会员卡</el-button>
    </div>

    <!-- 搜索表单 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="卡号">
          <el-input v-model="searchForm.cardNo" placeholder="请输入卡号" clearable />
        </el-form-item>
        <el-form-item label="会员姓名">
          <el-input v-model="searchForm.memberName" placeholder="请输入会员姓名" clearable />
        </el-form-item>
        <el-form-item label="卡状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="正常" value="ACTIVE" />
            <el-option label="冻结" value="FROZEN" />
            <el-option label="挂失" value="LOST" />
            <el-option label="过期" value="EXPIRED" />
          </el-select>
        </el-form-item>
        <el-form-item label="卡类型">
          <el-select v-model="searchForm.cardType" placeholder="请选择类型" clearable>
            <el-option label="基础卡" value="BASIC" />
            <el-option label="VIP卡" value="VIP" />
            <el-option label="超级VIP卡" value="SUPER_VIP" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">搜索</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card>
      <el-table :data="filteredCardList" v-loading="loading" stripe>
        <el-table-column prop="cardNo" label="卡号" width="150" />
        <el-table-column prop="memberName" label="会员姓名" width="120" />
        <el-table-column prop="cardType" label="卡类型" width="100">
          <template #default="{ row }">
            <el-tag :type="getCardTypeType(row.cardType)">
              {{ getCardTypeText(row.cardType) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="balance" label="余额" width="120">
          <template #default="{ row }">
            ¥{{ row.balance }}
          </template>
        </el-table-column>
        <el-table-column prop="points" label="积分" width="100" />
        <el-table-column prop="issueDate" label="发卡日期" width="120" />
        <el-table-column prop="expireDate" label="到期日期" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="300" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="editCard(row)">编辑</el-button>
            <el-button type="success" size="small" @click="showRechargeDialog(row)">充值</el-button>
            <el-button type="warning" size="small" @click="showConsumeDialog(row)">消费</el-button>
            <el-button 
              v-if="row.status === 'ACTIVE'" 
              type="danger" 
              size="small" 
              @click="reportLoss(row)"
            >
              挂失
            </el-button>
            <el-button 
              v-if="row.status === 'LOST'" 
              type="info" 
              size="small" 
              @click="unblockCard(row)"
            >
              解挂
            </el-button>
            <el-button type="danger" size="small" @click="deleteCard(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

    </el-card>

    <!-- 添加/编辑对话框 -->
    <el-dialog 
      v-model="dialogVisible" 
      :title="dialogTitle" 
      width="600px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="会员" prop="memberId">
          <el-select v-model="form.memberId" placeholder="请选择会员" filterable>
            <el-option 
              v-for="member in memberList" 
              :key="member.id" 
              :label="`${member.realName} (${member.memberNo})`" 
              :value="member.id" 
            />
          </el-select>
        </el-form-item>
        <el-form-item label="卡类型" prop="cardType">
          <el-select v-model="form.cardType" placeholder="请选择卡类型">
            <el-option label="基础卡" value="BASIC" />
            <el-option label="VIP卡" value="VIP" />
            <el-option label="超级VIP卡" value="SUPER_VIP" />
          </el-select>
        </el-form-item>
        <el-form-item label="初始余额" prop="balance">
          <el-input-number 
            v-model="form.balance" 
            :precision="2" 
            :min="0"
            placeholder="请输入初始余额"
          />
        </el-form-item>
        <el-form-item label="发卡日期" prop="issueDate">
          <el-date-picker 
            v-model="form.issueDate" 
            type="date" 
            placeholder="选择发卡日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="到期日期" prop="expireDate">
          <el-date-picker 
            v-model="form.expireDate" 
            type="date" 
            placeholder="选择到期日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="卡状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option label="正常" value="ACTIVE" />
            <el-option label="冻结" value="FROZEN" />
            <el-option label="挂失" value="LOST" />
            <el-option label="过期" value="EXPIRED" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>

    <!-- 充值对话框 -->
    <el-dialog v-model="rechargeDialogVisible" title="会员卡充值" width="400px">
      <el-form :model="rechargeForm" :rules="rechargeRules" ref="rechargeFormRef" label-width="100px">
        <el-form-item label="卡号">
          <el-input v-model="rechargeForm.cardNo" disabled />
        </el-form-item>
        <el-form-item label="当前余额">
          <el-input v-model="rechargeForm.currentBalance" disabled />
        </el-form-item>
        <el-form-item label="充值金额" prop="amount">
          <el-input-number 
            v-model="rechargeForm.amount" 
            :precision="2" 
            :min="0.01"
            placeholder="请输入充值金额"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="rechargeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitRecharge" :loading="rechargeSubmitting">确定</el-button>
      </template>
    </el-dialog>

    <!-- 消费对话框 -->
    <el-dialog v-model="consumeDialogVisible" title="会员卡消费" width="400px">
      <el-form :model="consumeForm" :rules="consumeRules" ref="consumeFormRef" label-width="100px">
        <el-form-item label="卡号">
          <el-input v-model="consumeForm.cardNo" disabled />
        </el-form-item>
        <el-form-item label="当前余额">
          <el-input v-model="consumeForm.currentBalance" disabled />
        </el-form-item>
        <el-form-item label="消费金额" prop="amount">
          <el-input-number 
            v-model="consumeForm.amount" 
            :precision="2" 
            :min="0.01"
            :max="consumeForm.currentBalance"
            placeholder="请输入消费金额"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="consumeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitConsume" :loading="consumeSubmitting">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { memberCardApi } from '@/api/memberCard'
import { memberApi } from '@/api/member'

// 响应式数据
const loading = ref(false)
const submitting = ref(false)
const rechargeSubmitting = ref(false)
const consumeSubmitting = ref(false)
const dialogVisible = ref(false)
const rechargeDialogVisible = ref(false)
const consumeDialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref()
const rechargeFormRef = ref()
const consumeFormRef = ref()
const allCards = ref([]) // 存储所有会员卡数据
const memberList = ref([])

// 搜索表单
const searchForm = reactive({
  cardNo: '',
  memberName: '',
  status: '',
  cardType: ''
})

// 过滤后的会员卡列表
const filteredCardList = computed(() => {
  return allCards.value.filter(card => {
    const searchCardNo = searchForm.cardNo.trim().toLowerCase()
    const searchMemberName = searchForm.memberName.trim().toLowerCase()
    
    const cardNoMatch = !searchCardNo || card.cardNo.toLowerCase().includes(searchCardNo)
    const memberNameMatch = !searchMemberName || card.memberName.toLowerCase().includes(searchMemberName)
    const statusMatch = !searchForm.status || card.status === searchForm.status
    const cardTypeMatch = !searchForm.cardType || card.cardType === searchForm.cardType
    
    return cardNoMatch && memberNameMatch && statusMatch && cardTypeMatch
  })
})

// 表单数据
const form = reactive({
  id: null,
  memberId: '',
  cardType: 'BASIC',
  balance: 0,
  issueDate: '',
  expireDate: '',
  status: 'ACTIVE'
})

// 充值表单
const rechargeForm = reactive({
  cardId: null,
  cardNo: '',
  currentBalance: 0,
  amount: 0
})

// 消费表单
const consumeForm = reactive({
  cardId: null,
  cardNo: '',
  currentBalance: 0,
  amount: 0
})

// 表单验证规则
const rules = {
  memberId: [
    { required: true, message: '请选择会员', trigger: 'change' }
  ],
  cardType: [
    { required: true, message: '请选择卡类型', trigger: 'change' }
  ],
  issueDate: [
    { required: true, message: '请选择发卡日期', trigger: 'change' }
  ],
  status: [
    { required: true, message: '请选择卡状态', trigger: 'change' }
  ]
}

const rechargeRules = {
  amount: [
    { required: true, message: '请输入充值金额', trigger: 'blur' },
    { type: 'number', min: 0.01, message: '充值金额必须大于0', trigger: 'blur' }
  ]
}

const consumeRules = {
  amount: [
    { required: true, message: '请输入消费金额', trigger: 'blur' },
    { type: 'number', min: 0.01, message: '消费金额必须大于0', trigger: 'blur' }
  ]
}

// 获取会员卡列表
const getCardList = async () => {
  loading.value = true
  try {
    const listRes = await memberCardApi.getList()
    allCards.value = listRes.data || []
  } catch (error) {
    ElMessage.error('获取会员卡列表失败')
  } finally {
    loading.value = false
  }
}

// 获取会员列表
const getMemberList = async () => {
  try {
    const response = await memberApi.getList()
    memberList.value = response.data || []
    memberList.value = response.data || []
  } catch (error) {
    ElMessage.error('获取会员列表失败')
  }
}

// 搜索 (前端筛选，无需重新获取数据)
const search = () => {
  // The computed property 'filteredCardList' will update automatically.
  // This function can be kept for explicitness or removed if the search button triggers updates reactively.
}

// 重置搜索
const resetSearch = () => {
  Object.keys(searchForm).forEach(key => {
    searchForm[key] = ''
  })
  search()
}

// 显示添加对话框
const showAddDialog = () => {
  dialogTitle.value = '添加会员卡'
  dialogVisible.value = true
  resetForm()
}

// 编辑会员卡
const editCard = (row) => {
  dialogTitle.value = '编辑会员卡'
  Object.assign(form, row)
  dialogVisible.value = true
}

// 删除会员卡
const deleteCard = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这张会员卡吗？', '提示', {
      type: 'warning'
    })
    await memberCardApi.delete(row.id)
    ElMessage.success('删除成功')
    getCardList()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

// 显示充值对话框
const showRechargeDialog = (row) => {
  rechargeForm.cardId = row.id
  rechargeForm.cardNo = row.cardNo
  rechargeForm.currentBalance = row.balance
  rechargeForm.amount = 0
  rechargeDialogVisible.value = true
}

// 提交充值
const submitRecharge = async () => {
  if (!rechargeFormRef.value) return
  
  try {
    await rechargeFormRef.value.validate()
    rechargeSubmitting.value = true
    
    await memberCardApi.recharge(rechargeForm.cardId, rechargeForm.amount)
    
    ElMessage.success('充值成功')
    rechargeDialogVisible.value = false
    getCardList()
  } catch (error) {
    ElMessage.error('充值失败')
  } finally {
    rechargeSubmitting.value = false
  }
}

// 显示消费对话框
const showConsumeDialog = (row) => {
  consumeForm.cardId = row.id
  consumeForm.cardNo = row.cardNo
  consumeForm.currentBalance = row.balance
  consumeForm.amount = 0
  consumeDialogVisible.value = true
}

// 提交消费
const submitConsume = async () => {
  if (!consumeFormRef.value) return
  
  try {
    await consumeFormRef.value.validate()
    consumeSubmitting.value = true
    
    // 补充消费接口时可改为 memberCardApi.consume
    await memberCardApi.consume(consumeForm.cardId, consumeForm.amount)
    
    ElMessage.success('消费成功')
    consumeDialogVisible.value = false
    getCardList()
  } catch (error) {
    ElMessage.error('消费失败')
  } finally {
    consumeSubmitting.value = false
  }
}

// 挂失
const reportLoss = async (row) => {
  try {
    await ElMessageBox.confirm('确定要挂失这张会员卡吗？', '提示', {
      type: 'warning'
    })
    await memberCardApi.reportLoss(row.id)
    ElMessage.success('挂失成功')
    getCardList()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('挂失失败')
    }
  }
}

// 解挂
const unblockCard = async (row) => {
  try {
    await ElMessageBox.confirm('确定要解挂这张会员卡吗？', '提示', {
      type: 'warning'
    })
    await memberCardApi.unblock(row.id)
    ElMessage.success('解挂成功')
    getCardList()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('解挂失败')
    }
  }
}

// 提交表单
const submitForm = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    submitting.value = true
    
    if (form.id) {
      await memberCardApi.update(form)
      ElMessage.success('更新成功')
    } else {
      await memberCardApi.add(form)
      ElMessage.success('添加成功')
    }
    
    dialogVisible.value = false
    getCardList()
  } catch (error) {
    ElMessage.error('操作失败')
  } finally {
    submitting.value = false
  }
}

// 重置表单
const resetForm = () => {
  if (formRef.value) {
    formRef.value.resetFields()
  }
  Object.keys(form).forEach(key => {
    if (key === 'cardType') {
      form[key] = 'BASIC'
    } else if (key === 'balance') {
      form[key] = 0
    } else if (key === 'status') {
      form[key] = 'ACTIVE'
    } else {
      form[key] = ''
    }
  })
  form.id = null
}

// 状态处理
const getStatusType = (status) => {
  const statusMap = {
    'ACTIVE': 'success',
    'FROZEN': 'warning',
    'LOST': 'danger',
    'EXPIRED': ''
  }
  return statusMap[status] || ''
}

const getStatusText = (status) => {
  const statusMap = {
    'ACTIVE': '正常',
    'FROZEN': '冻结',
    'LOST': '挂失',
    'EXPIRED': '过期'
  }
  return statusMap[status] || status
}

const getCardTypeType = (cardType) => {
  const typeMap = {
    'BASIC': '',
    'VIP': 'warning',
    'SUPER_VIP': 'danger'
  }
  return typeMap[cardType] || ''
}

const getCardTypeText = (cardType) => {
  const typeMap = {
    'BASIC': '基础卡',
    'VIP': 'VIP卡',
    'SUPER_VIP': '超级VIP卡'
  }
  return typeMap[cardType] || cardType
}

// 初始化
onMounted(() => {
  getCardList()
  getMemberList()
})
</script>

<style scoped>
.member-card-list {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
  color: #303133;
}

.search-card {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
