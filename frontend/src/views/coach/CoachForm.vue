<template>
  <el-form
    ref="formRef"
    :model="form"
    :rules="rules"
    label-width="100px"
    @submit.prevent
  >
    <el-form-item label="教练号" prop="coachNo">
      <el-input v-model="form.coachNo" placeholder="请输入教练号" />
    </el-form-item>
    
    <el-form-item label="姓名" prop="name">
      <el-input v-model="form.name" placeholder="请输入姓名" />
    </el-form-item>
    
    <el-form-item label="手机号" prop="phone">
      <el-input v-model="form.phone" placeholder="请输入手机号" />
    </el-form-item>
    
    <el-form-item label="邮箱" prop="email">
      <el-input v-model="form.email" placeholder="请输入邮箱" />
    </el-form-item>
    
    <el-form-item label="性别" prop="gender">
      <el-radio-group v-model="form.gender">
        <el-radio label="MALE">男</el-radio>
        <el-radio label="FEMALE">女</el-radio>
      </el-radio-group>
    </el-form-item>
    
    <el-form-item label="生日" prop="birthDate">
      <el-date-picker
        v-model="form.birthDate"
        type="date"
        placeholder="选择生日"
        style="width: 100%"
      />
    </el-form-item>
    
    <el-form-item label="专长" prop="specialty">
      <el-input v-model="form.specialty" placeholder="请输入专长" />
    </el-form-item>
    
    <el-form-item label="入职日期" prop="hireDate">
      <el-date-picker
        v-model="form.hireDate"
        type="date"
        placeholder="选择入职日期"
        style="width: 100%"
      />
    </el-form-item>
    
    <el-form-item label="状态" prop="status">
      <el-select v-model="form.status" placeholder="请选择状态" style="width: 100%">
        <el-option label="在职" value="ACTIVE" />
        <el-option label="离职" value="INACTIVE" />
        <el-option label="请假" value="ON_LEAVE" />
      </el-select>
    </el-form-item>
    
    <el-form-item label="备注" prop="remark">
      <el-input
        v-model="form.remark"
        type="textarea"
        :rows="3"
        placeholder="请输入备注"
      />
    </el-form-item>
    
    <el-form-item>
      <el-button type="primary" @click="handleSubmit">确定</el-button>
      <el-button @click="handleCancel">取消</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
import { ref, reactive, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { coachApi } from '@/api/coach'

const props = defineProps({
  formData: {
    type: Object,
    default: () => ({})
  }
})

const emit = defineEmits(['submit', 'cancel'])

const formRef = ref(null)

const form = reactive({
  coachNo: '',
  name: '',
  phone: '',
  email: '',
  gender: 'MALE',
  birthDate: '',
  specialty: '',
  hireDate: '',
  status: 'ACTIVE',
  remark: ''
})

const rules = {
  coachNo: [
    { required: true, message: '请输入教练号', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  specialty: [
    { required: true, message: '请输入专长', trigger: 'blur' }
  ],
  hireDate: [
    { required: true, message: '请选择入职日期', trigger: 'change' }
  ],
  status: [
    { required: true, message: '请选择状态', trigger: 'change' }
  ]
}

// 监听表单数据变化
watch(() => props.formData, (newVal) => {
  if (newVal && Object.keys(newVal).length > 0) {
    Object.assign(form, newVal)
  } else {
    // 重置表单
    Object.assign(form, {
      coachNo: '',
      name: '',
      phone: '',
      email: '',
      gender: 'MALE',
      birthDate: '',
      specialty: '',
      hireDate: '',
      status: 'ACTIVE',
      remark: ''
    })
  }
}, { immediate: true, deep: true })

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    
    // 生成教练号（如果是新增）
    if (!form.coachNo) {
      const res = await coachApi.generateCoachNo()
      form.coachNo = res.data
    }
    
    emit('submit', { ...form })
  } catch (error) {
    console.error('Form validation failed:', error)
  }
}

const handleCancel = () => {
  emit('cancel')
}
</script>

<style scoped>
.el-form {
  padding: 20px;
}
</style> 