<template>
  <el-form
    ref="formRef"
    :model="form"
    :rules="rules"
    label-width="100px"
    @submit.prevent
  >
    <el-form-item label="器材号" prop="equipmentNo">
      <el-input v-model="form.equipmentNo" placeholder="请输入器材号" />
    </el-form-item>
    
    <el-form-item label="器材名称" prop="name">
      <el-input v-model="form.name" placeholder="请输入器材名称" />
    </el-form-item>
    
    <el-form-item label="器材分类" prop="categoryId">
      <el-select v-model="form.categoryId" placeholder="请选择器材分类" style="width: 100%">
        <el-option
          v-for="category in categoryList"
          :key="category.id"
          :label="category.name"
          :value="category.id"
        />
      </el-select>
    </el-form-item>
    
    <el-form-item label="品牌" prop="brand">
      <el-input v-model="form.brand" placeholder="请输入品牌" />
    </el-form-item>
    
    <el-form-item label="型号" prop="model">
      <el-input v-model="form.model" placeholder="请输入型号" />
    </el-form-item>
    
    <el-form-item label="位置" prop="location">
      <el-input v-model="form.location" placeholder="请输入位置" />
    </el-form-item>
    
    <el-form-item label="购买日期" prop="purchaseDate">
      <el-date-picker
        v-model="form.purchaseDate"
        type="date"
        placeholder="选择购买日期"
        style="width: 100%"
      />
    </el-form-item>
    
    <el-form-item label="购买价格" prop="purchasePrice">
      <el-input-number
        v-model="form.purchasePrice"
        :min="0"
        :precision="2"
        placeholder="请输入购买价格"
        style="width: 100%"
      />
    </el-form-item>
    
    <el-form-item label="器材状态" prop="status">
      <el-radio-group v-model="form.status">
        <el-radio label="NORMAL">正常</el-radio>
        <el-radio label="MAINTENANCE">维修中</el-radio>
        <el-radio label="SCRAPPED">报废</el-radio>
      </el-radio-group>
    </el-form-item>
    
    <el-form-item label="最后维护" prop="lastMaintenanceDate">
      <el-date-picker
        v-model="form.lastMaintenanceDate"
        type="date"
        placeholder="选择最后维护日期"
        style="width: 100%"
      />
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
import { equipmentApi } from '@/api/equipment'

const props = defineProps({
  formData: {
    type: Object,
    default: () => ({})
  },
  categoryList: {
    type: Array,
    default: () => []
  }
})

const emit = defineEmits(['submit', 'cancel'])

const formRef = ref(null)

const form = reactive({
  equipmentNo: '',
  name: '',
  categoryId: '',
  brand: '',
  model: '',
  location: '',
  purchaseDate: '',
  purchasePrice: 0,
  status: 'NORMAL',
  lastMaintenanceDate: '',
  remark: ''
})

const rules = {
  equipmentNo: [
    { required: true, message: '请输入器材号', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入器材名称', trigger: 'blur' }
  ],
  categoryId: [
    { required: true, message: '请选择器材分类', trigger: 'change' }
  ],
  brand: [
    { required: true, message: '请输入品牌', trigger: 'blur' }
  ],
  model: [
    { required: true, message: '请输入型号', trigger: 'blur' }
  ],
  location: [
    { required: true, message: '请输入位置', trigger: 'blur' }
  ],
  purchaseDate: [
    { required: true, message: '请选择购买日期', trigger: 'change' }
  ],
  purchasePrice: [
    { required: true, message: '请输入购买价格', trigger: 'blur' }
  ],
  status: [
    { required: true, message: '请选择器材状态', trigger: 'change' }
  ]
}

// 监听表单数据变化
watch(() => props.formData, (newVal) => {
  if (newVal && Object.keys(newVal).length > 0) {
    Object.assign(form, newVal)
  } else {
    // 重置表单
    Object.assign(form, {
      equipmentNo: '',
      name: '',
      categoryId: '',
      brand: '',
      model: '',
      location: '',
      purchaseDate: '',
      purchasePrice: 0,
      status: 'NORMAL',
      lastMaintenanceDate: '',
      remark: ''
    })
  }
}, { immediate: true, deep: true })

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    
    // 生成器材号（如果是新增）
    if (!form.equipmentNo) {
      const res = await equipmentApi.generateEquipmentNo()
      form.equipmentNo = res.data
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
