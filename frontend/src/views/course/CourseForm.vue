<template>
  <el-form
    ref="formRef"
    :model="form"
    :rules="rules"
    label-width="100px"
    @submit.prevent
  >
    <el-form-item label="课程名称" prop="courseName">
      <el-input v-model="form.courseName" placeholder="请输入课程名称" />
    </el-form-item>
    
    <el-form-item label="课程分类" prop="categoryId">
      <el-select v-model="form.categoryId" placeholder="请选择课程分类" style="width: 100%">
        <el-option
          v-for="category in categoryList"
          :key="category.id"
          :label="category.name"
          :value="category.id"
        />
      </el-select>
    </el-form-item>
    
    <el-form-item label="课程描述" prop="description">
      <el-input
        v-model="form.description"
        type="textarea"
        :rows="3"
        placeholder="请输入课程描述"
      />
    </el-form-item>
    
    <el-form-item label="课程时长" prop="duration">
      <el-input-number
        v-model="form.duration"
        :min="15"
        :max="180"
        :step="15"
        placeholder="请输入时长(分钟)"
        style="width: 100%"
      />
    </el-form-item>
    
    <el-form-item label="课程价格" prop="price">
      <el-input-number
        v-model="form.price"
        :min="0"
        :precision="2"
        placeholder="请输入价格"
        style="width: 100%"
      />
    </el-form-item>
    
    <el-form-item label="难度等级" prop="difficultyLevel">
      <el-select v-model="form.difficultyLevel" placeholder="请选择难度等级" style="width: 100%">
        <el-option label="初级" value="BEGINNER" />
        <el-option label="中级" value="INTERMEDIATE" />
        <el-option label="高级" value="ADVANCED" />
      </el-select>
    </el-form-item>
    
    <el-form-item label="课程状态" prop="status">
      <el-radio-group v-model="form.status">
        <el-radio label="ACTIVE">启用</el-radio>
        <el-radio label="INACTIVE">禁用</el-radio>
      </el-radio-group>
    </el-form-item>
    
    <el-form-item label="备注" prop="remark">
      <el-input
        v-model="form.remark"
        type="textarea"
        :rows="2"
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
    courseName: '',
    categoryId: '',
    description: '',
    duration: 60,
    difficultyLevel: 'BEGINNER',
    price: 0,
    status: 'ACTIVE',
    remark: ''
  })

  const rules = {
  courseName: [
    { required: true, message: '请输入课程名称', trigger: 'blur' }
  ],
  categoryId: [
    { required: true, message: '请选择课程分类', trigger: 'change' }
  ],
  description: [
    { required: true, message: '请输入课程描述', trigger: 'blur' }
  ],
  duration: [
    { required: true, message: '请输入课程时长', trigger: 'blur' }
  ],
    difficultyLevel: [
      { required: true, message: '请选择难度等级', trigger: 'change' }
    ],
  price: [
    { required: true, message: '请输入课程价格', trigger: 'blur' }
  ],
  status: [
    { required: true, message: '请选择课程状态', trigger: 'change' }
  ]
}

// 监听表单数据变化
watch(() => props.formData, (newVal) => {
  if (newVal && Object.keys(newVal).length > 0) {
    Object.assign(form, newVal)
  } else {
    // 重置表单
    Object.assign(form, {
      courseName: '',
      categoryId: '',
      description: '',
      duration: 60,
      difficultyLevel: 'BEGINNER',
      price: 0,
      status: 'ACTIVE',
      remark: ''
    })
  }
}, { immediate: true, deep: true })

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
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