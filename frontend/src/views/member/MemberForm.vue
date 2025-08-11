<template>
  <el-form
    ref="formRef"
    :model="form"
    :rules="rules"
    label-width="100px"
    label-position="right"
  >
    <el-form-item label="会员号" prop="memberNo">
      <el-input v-model="form.memberNo" placeholder="请输入会员号" />
    </el-form-item>
    <el-form-item label="姓名" prop="name">
      <el-input v-model="form.name" placeholder="请输入姓名" />
    </el-form-item>
    <el-form-item label="手机号" prop="phone">
      <el-input v-model="form.phone" placeholder="请输入手机号" />
    </el-form-item>
    <el-form-item label="会员等级" prop="memberLevel">
      <el-select v-model="form.memberLevel" placeholder="请选择会员等级">
        <el-option label="青铜" value="BRONZE" />
        <el-option label="白银" value="SILVER" />
        <el-option label="黄金" value="GOLD" />
        <el-option label="钻石" value="DIAMOND" />
      </el-select>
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
    <el-form-item label="备注" prop="remark">
      <el-input
        v-model="form.remark"
        type="textarea"
        placeholder="请输入备注信息"
      />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="submitForm">确认</el-button>
      <el-button @click="$emit('cancel')">取消</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'

const props = defineProps({
  formData: {
    type: Object,
    default: () => ({})
  }
})

const emit = defineEmits(['submit', 'cancel'])

const formRef = ref(null)
const form = ref({
  memberNo: '',
  name: '',
  phone: '',
  memberLevel: 'BRONZE',
  expireDate: '',
  remark: ''
})

// 监听props变化，更新表单数据
watch(
  () => props.formData,
  (newVal) => {
    if (newVal) {
      form.value = { ...newVal }
    }
  },
  { immediate: true, deep: true }
)

// 表单验证规则
const rules = {
  memberNo: [
    { required: true, message: '请输入会员号', trigger: 'blur' },
    { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  memberLevel: [
    { required: true, message: '请选择会员等级', trigger: 'change' }
  ],
  expireDate: [
    { required: true, message: '请选择到期日期', trigger: 'change' }
  ]
}

// 提交表单
const submitForm = async () => {
  try {
    await formRef.value.validate()
    
    // 生成会员号（如果是新增）
    if (!form.value.memberNo) {
      // TODO: 调用生成会员号API
      form.value.memberNo = 'M' + Date.now()
    }
    
    emit('submit', { ...form.value })
  } catch (error) {
    console.error('Form validation failed:', error)
  }
}
</script>

<style scoped>
.el-form {
  max-width: 460px;
  margin: 0 auto;
}
</style>
