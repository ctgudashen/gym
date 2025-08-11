<template>
  <div class="member-card-form">
    <div class="page-header">
      <h2>{{ isEdit ? '编辑会员卡' : '添加会员卡' }}</h2>
      <el-button @click="$router.back()">返回</el-button>
    </div>

    <el-card>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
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
          </el-col>
          <el-col :span="12">
            <el-form-item label="卡类型" prop="cardType">
              <el-select v-model="form.cardType" placeholder="请选择卡类型">
                <el-option label="基础卡" value="BASIC" />
                <el-option label="VIP卡" value="VIP" />
                <el-option label="超级VIP卡" value="SUPER_VIP" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="初始余额" prop="balance">
              <el-input-number 
                v-model="form.balance" 
                :precision="2" 
                :min="0"
                placeholder="请输入初始余额"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发卡日期" prop="issueDate">
              <el-date-picker 
                v-model="form.issueDate" 
                type="date" 
                placeholder="选择发卡日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="到期日期" prop="expireDate">
              <el-date-picker 
                v-model="form.expireDate" 
                type="date" 
                placeholder="选择到期日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="卡状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option label="正常" value="ACTIVE" />
                <el-option label="冻结" value="FROZEN" />
                <el-option label="挂失" value="LOST" />
                <el-option label="过期" value="EXPIRED" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item>
          <el-button type="primary" @click="submitForm" :loading="submitting">
            {{ isEdit ? '更新' : '添加' }}
          </el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { memberApi } from '@/api/member'
import { memberCardApi } from '@/api/memberCard'

const route = useRoute()
const router = useRouter()

// 响应式数据
const submitting = ref(false)
const formRef = ref()
const memberList = ref([])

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

// 计算属性
const isEdit = computed(() => !!route.params.id)

// 获取会员列表
const getMemberList = async () => {
  try {
    const response = await memberApi.getList()
    memberList.value = response.data || []
  } catch (error) {
    ElMessage.error('获取会员列表失败')
  }
}

// 获取会员卡详情
const getCardDetail = async (id) => {
  try {
    const response = await memberCardApi.getById(id)
    Object.assign(form, response.data)
  } catch (error) {
    ElMessage.error('获取会员卡详情失败')
  }
}

// 提交表单
const submitForm = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    submitting.value = true
    
    if (isEdit.value) {
      await memberCardApi.update(form)
      ElMessage.success('更新成功')
    } else {
      await memberCardApi.add(form)
      ElMessage.success('添加成功')
    }
    
    router.back()
  } catch (error) {
    ElMessage.error('操作失败')
  } finally {
    submitting.value = false
  }
}

// 初始化
onMounted(() => {
  getMemberList()
  
  if (isEdit.value) {
    getCardDetail(route.params.id)
  }
})
</script>

<style scoped>
.member-card-form {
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
</style>
