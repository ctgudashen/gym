# 健身房管理系统前端

基于 Vue 3 + Element Plus 的健身房管理系统前端界面。

## 功能特性

### 已完善的功能

1. **用户认证**
   - 登录/注册功能
   - JWT Token 认证
   - 路由守卫

2. **仪表盘**
   - 实时统计数据展示
   - 今日课程安排
   - 最新会员信息

3. **会员管理**
   - 会员列表展示
   - 添加/编辑会员
   - 会员搜索和筛选
   - 会员状态管理

4. **教练管理**
   - 教练列表展示
   - 添加/编辑教练
   - 教练信息管理
   - 教练状态管理

5. **课程管理**
   - 课程列表展示
   - 添加/编辑课程
   - 课程分类管理
   - 课程状态管理

6. **器材管理**
   - 器材列表展示
   - 添加/编辑器材
   - 器材分类管理
   - 器材状态管理

### 待完善的功能

1. **课程安排管理**
   - 课程时间安排
   - 教练排班管理
   - 课程冲突检测

2. **预约管理**
   - 会员课程预约
   - 预约状态管理
   - 预约统计

3. **会员卡管理**
   - 会员卡信息管理
   - 充值/消费记录
   - 余额管理

4. **数据统计**
   - 图表展示
   - 数据导出
   - 报表生成

## 技术栈

- **Vue 3** - 渐进式 JavaScript 框架
- **Element Plus** - Vue 3 组件库
- **Vue Router** - 官方路由管理器
- **Axios** - HTTP 客户端
- **Vite** - 构建工具

## 项目结构

```
frontend/
├── src/
│   ├── api/                 # API 接口
│   │   ├── member.js        # 会员管理 API
│   │   ├── coach.js         # 教练管理 API
│   │   ├── course.js        # 课程管理 API
│   │   ├── equipment.js     # 器材管理 API
│   │   ├── memberCard.js    # 会员卡管理 API
│   │   ├── courseSchedule.js # 课程安排 API
│   │   └── courseBooking.js # 课程预约 API
│   ├── views/               # 页面组件
│   │   ├── Layout.vue       # 主布局
│   │   ├── Login.vue        # 登录页面
│   │   ├── Dashboard.vue    # 仪表盘
│   │   ├── member/          # 会员管理
│   │   ├── coach/           # 教练管理
│   │   ├── course/          # 课程管理
│   │   ├── equipment/       # 器材管理
│   │   └── ...
│   ├── utils/               # 工具函数
│   │   └── request.js       # HTTP 请求封装
│   ├── router/              # 路由配置
│   │   └── index.js
│   ├── App.vue              # 根组件
│   └── main.js              # 入口文件
├── package.json
├── vite.config.js           # Vite 配置
└── README.md
```

## 安装和运行

### 1. 安装依赖

```bash
cd frontend
npm install
```

### 2. 启动开发服务器

```bash
npm run dev
```

访问 http://localhost:3000

### 3. 构建生产版本

```bash
npm run build
```

## API 接口说明

### 基础配置

- 基础URL: `http://localhost:8080`
- 代理配置: `/api` -> `http://localhost:8080`

### 主要接口

#### 会员管理
- `GET /member/list` - 获取会员列表
- `POST /member/add` - 添加会员
- `PUT /member/update` - 更新会员
- `DELETE /member/{id}` - 删除会员

#### 教练管理
- `GET /coach/list` - 获取教练列表
- `POST /coach/add` - 添加教练
- `PUT /coach/update` - 更新教练
- `DELETE /coach/{id}` - 删除教练

#### 课程管理
- `GET /course/list` - 获取课程列表
- `POST /course/add` - 添加课程
- `PUT /course/update` - 更新课程
- `DELETE /course/{id}` - 删除课程

#### 器材管理
- `GET /equipment/list` - 获取器材列表
- `POST /equipment/add` - 添加器材
- `PUT /equipment/update` - 更新器材
- `DELETE /equipment/{id}` - 删除器材

## 使用说明

### 1. 登录系统

1. 访问 http://localhost:3000
2. 输入用户名和密码
3. 点击登录按钮

### 2. 会员管理

1. 点击左侧菜单"会员管理"
2. 查看会员列表
3. 点击"添加会员"按钮新增会员
4. 点击"编辑"按钮修改会员信息
5. 点击"删除"按钮删除会员

### 3. 教练管理

1. 点击左侧菜单"教练管理"
2. 查看教练列表
3. 点击"添加教练"按钮新增教练
4. 点击"编辑"按钮修改教练信息
5. 点击"删除"按钮删除教练

### 4. 课程管理

1. 点击左侧菜单"课程管理"
2. 查看课程列表
3. 点击"添加课程"按钮新增课程
4. 点击"编辑"按钮修改课程信息
5. 点击"删除"按钮删除课程

### 5. 器材管理

1. 点击左侧菜单"器材管理"
2. 查看器材列表
3. 点击"添加器材"按钮新增器材
4. 点击"编辑"按钮修改器材信息
5. 点击"删除"按钮删除器材

## 开发指南

### 添加新页面

1. 在 `src/views/` 下创建新的页面组件
2. 在 `src/router/index.js` 中添加路由配置
3. 在 `src/views/Layout.vue` 中添加菜单项

### 添加新 API

1. 在 `src/api/` 下创建新的 API 文件
2. 使用 `request` 工具函数发送请求
3. 在页面组件中导入并使用

### 样式规范

- 使用 Element Plus 组件库
- 遵循 Vue 3 Composition API 规范
- 使用 scoped 样式避免样式冲突

## 注意事项

1. 确保后端服务运行在 `http://localhost:8080`
2. 确保数据库已正确配置并包含测试数据
3. 所有 API 请求都需要有效的 JWT Token
4. 建议使用 Chrome 或 Firefox 浏览器

## 常见问题

### Q: 登录失败怎么办？
A: 检查后端服务是否正常运行，确认用户名密码是否正确。

### Q: 页面显示空白怎么办？
A: 检查浏览器控制台是否有错误信息，确认路由配置是否正确。

### Q: API 请求失败怎么办？
A: 检查后端服务状态，确认 API 接口是否正确实现。

## 更新日志

### v1.0.0 (2024-01-01)
- 完成基础框架搭建
- 实现用户认证功能
- 完成会员、教练、课程、器材管理模块
- 实现仪表盘统计功能
