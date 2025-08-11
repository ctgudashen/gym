import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Layout from '../views/Layout.vue'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue')
      },
      {
        path: 'member',
        name: 'Member',
        component: () => import('../views/member/MemberList.vue')
      },
      {
        path: 'member/add',
        name: 'MemberAdd',
        component: () => import('../views/member/MemberForm.vue')
      },
      {
        path: 'member/edit/:id',
        name: 'MemberEdit',
        component: () => import('../views/member/MemberForm.vue')
      },
      {
        path: 'coach',
        name: 'Coach',
        component: () => import('../views/coach/CoachList.vue')
      },
      {
        path: 'coach/add',
        name: 'CoachAdd',
        component: () => import('../views/coach/CoachForm.vue')
      },
      {
        path: 'coach/edit/:id',
        name: 'CoachEdit',
        component: () => import('../views/coach/CoachForm.vue')
      },
      {
        path: 'course',
        name: 'Course',
        component: () => import('../views/course/CourseList.vue')
      },
      {
        path: 'course/add',
        name: 'CourseAdd',
        component: () => import('../views/course/CourseForm.vue')
      },
      {
        path: 'course/edit/:id',
        name: 'CourseEdit',
        component: () => import('../views/course/CourseForm.vue')
      },
      {
        path: 'course-schedule',
        name: 'CourseSchedule',
        component: () => import('../views/CourseScheduleList.vue')
      },
      {
        path: 'course-schedule/add',
        name: 'CourseScheduleAdd',
        component: () => import('../views/schedule/CourseScheduleForm.vue')
      },
      {
        path: 'course-schedule/edit/:id',
        name: 'CourseScheduleEdit',
        component: () => import('../views/schedule/CourseScheduleForm.vue')
      },
      {
        path: 'course-booking',
        name: 'CourseBooking',
        component: () => import('../views/booking/CourseBookingList.vue')
      },
      {
        path: 'equipment',
        name: 'Equipment',
        component: () => import('../views/equipment/EquipmentList.vue')
      },
      {
        path: 'equipment/add',
        name: 'EquipmentAdd',
        component: () => import('../views/equipment/EquipmentForm.vue')
      },
      {
        path: 'equipment/edit/:id',
        name: 'EquipmentEdit',
        component: () => import('../views/equipment/EquipmentForm.vue')
      },
      {
        path: 'member-card',
        name: 'MemberCard',
        component: () => import('../views/card/MemberCardList.vue')
      },
      {
        path: 'member-card/add',
        name: 'MemberCardAdd',
        component: () => import('../views/card/MemberCardForm.vue')
      },
      {
        path: 'member-card/edit/:id',
        name: 'MemberCardEdit',
        component: () => import('../views/card/MemberCardForm.vue')
      },
      {
        path: 'course-category',
        name: 'CourseCategory',
        component: () => import('../views/category/CourseCategoryList.vue')
      },
      {
        path: 'equipment-category',
        name: 'EquipmentCategory',
        component: () => import('../views/category/EquipmentCategoryList.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router 