<template>
  <el-container class="layout-container">
    <!-- 侧边栏 -->
    <el-aside width="250px" class="sidebar">
      <div class="logo">
        <h2>健身中心管理系统</h2>
      </div>
      <el-menu
        :default-active="$route.path"
        class="sidebar-menu"
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
        router
      >
        <el-menu-item index="/dashboard">
          <el-icon><DataBoard /></el-icon>
          <span>仪表盘</span>
        </el-menu-item>
        
        <el-sub-menu index="member">
          <template #title>
            <el-icon><User /></el-icon>
            <span>会员管理</span>
          </template>
          <el-menu-item index="/member">会员列表</el-menu-item>
          <el-menu-item index="/member/add">添加会员</el-menu-item>
        </el-sub-menu>
        
        <el-sub-menu index="coach">
          <template #title>
            <el-icon><Avatar /></el-icon>
            <span>教练管理</span>
          </template>
          <el-menu-item index="/coach">教练列表</el-menu-item>
          <el-menu-item index="/coach/add">添加教练</el-menu-item>
        </el-sub-menu>
        
        <el-sub-menu index="course">
          <template #title>
            <el-icon><Calendar /></el-icon>
            <span>课程管理</span>
          </template>
          <el-menu-item index="/course">课程列表</el-menu-item>
          <el-menu-item index="/course/add">添加课程</el-menu-item>
          <el-menu-item index="/course-category">课程类型</el-menu-item>
          <el-menu-item index="/course-schedule">课程安排</el-menu-item>
          <el-menu-item index="/course-schedule/add">添加安排</el-menu-item>
        </el-sub-menu>
        
        <el-sub-menu index="booking">
          <template #title>
            <el-icon><Tickets /></el-icon>
            <span>预约管理</span>
          </template>
          <el-menu-item index="/course-booking">预约列表</el-menu-item>
        </el-sub-menu>
        
        <el-sub-menu index="equipment">
          <template #title>
            <el-icon><Box /></el-icon>
            <span>器材管理</span>
          </template>
          <el-menu-item index="/equipment">器材列表</el-menu-item>
          <el-menu-item index="/equipment/add">添加器材</el-menu-item>
          <el-menu-item index="/equipment-category">器材类型</el-menu-item>
        </el-sub-menu>
        
        <el-sub-menu index="card">
          <template #title>
            <el-icon><CreditCard /></el-icon>
            <span>会员卡管理</span>
          </template>
          <el-menu-item index="/member-card">会员卡列表</el-menu-item>
          <el-menu-item index="/member-card/add">添加会员卡</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-aside>

    <!-- 主内容区 -->
    <el-container>
      <!-- 顶部导航 -->
      <el-header class="header">
        <div class="header-left">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentPageTitle }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="header-right">
          <el-dropdown @command="handleCommand">
            <span class="user-info">
              <el-avatar :size="32" icon="UserFilled" />
              <span class="username">{{ username }}</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">个人信息</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>

      <!-- 内容区 -->
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox } from 'element-plus'

const route = useRoute()
const router = useRouter()

const username = ref('管理员')

// 当前页面标题
const currentPageTitle = computed(() => {
  const routeMap = {
    '/dashboard': '仪表盘',
    '/member': '会员管理',
    '/member/add': '添加会员',
    '/member/edit': '编辑会员',
    '/coach': '教练管理',
    '/coach/add': '添加教练',
    '/coach/edit': '编辑教练',
    '/course': '课程管理',
    '/course/add': '添加课程',
    '/course/edit': '编辑课程',
    '/course-schedule': '课程安排',
    '/course-schedule/add': '添加安排',
    '/course-schedule/edit': '编辑安排',
    '/course-booking': '预约管理',
    '/equipment': '器材管理',
    '/equipment/add': '添加器材',
    '/equipment/edit': '编辑器材',
    '/member-card': '会员卡管理',
    '/member-card/add': '添加会员卡',
    '/member-card/edit': '编辑会员卡'
  }
  return routeMap[route.path] || '页面'
})

// 处理用户操作
const handleCommand = async (command) => {
  if (command === 'logout') {
    try {
      await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      localStorage.removeItem('token')
      router.push('/login')
    } catch {
      // 用户取消
    }
  } else if (command === 'profile') {
    // 跳转到个人信息页面
    console.log('个人信息')
  }
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
}

.sidebar {
  background-color: #304156;
  color: #bfcbd9;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #2b2f3a;
  color: #fff;
}

.logo h2 {
  font-size: 16px;
  margin: 0;
}

.sidebar-menu {
  border-right: none;
}

.header {
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}

.header-left {
  flex: 1;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.user-info:hover {
  background-color: #f5f5f5;
}

.username {
  margin: 0 8px;
  color: #333;
}

.main-content {
  background-color: #f0f2f5;
  padding: 20px;
}
</style> 