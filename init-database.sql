-- 创建数据库
CREATE DATABASE IF NOT EXISTS fish_gym DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE fish_gym;

-- 删除已存在的表（如果存在）
DROP TABLE IF EXISTS role_permissions;
DROP TABLE IF EXISTS user_roles;
DROP TABLE IF EXISTS permissions;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS member_cards;
DROP TABLE IF EXISTS course_bookings;
DROP TABLE IF EXISTS course_schedules;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS course_categories;
DROP TABLE IF EXISTS equipment;
DROP TABLE IF EXISTS equipment_categories;
DROP TABLE IF EXISTS coaches;
DROP TABLE IF EXISTS members;
DROP TABLE IF EXISTS users;

-- 创建用户表
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码(加密存储)',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT '邮箱',
    phone VARCHAR(20) NOT NULL UNIQUE COMMENT '手机号',
    real_name VARCHAR(50) NOT NULL COMMENT '真实姓名',
    gender ENUM('M', 'F', 'U') DEFAULT 'U' COMMENT '性别:M-男,F-女,U-未知',
    status ENUM('ACTIVE', 'INACTIVE', 'LOCKED') DEFAULT 'ACTIVE' COMMENT '账户状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_phone (phone)
) COMMENT '用户基本信息表';

-- 创建角色表
CREATE TABLE roles (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    role_name VARCHAR(50) NOT NULL UNIQUE COMMENT '角色名称',
    role_code VARCHAR(30) NOT NULL UNIQUE COMMENT '角色代码',
    description TEXT COMMENT '角色描述',
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE' COMMENT '角色状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_role_code (role_code)
) COMMENT '角色表';

-- 创建权限表
CREATE TABLE permissions (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '权限ID',
    permission_name VARCHAR(50) NOT NULL UNIQUE COMMENT '权限名称',
    permission_code VARCHAR(50) NOT NULL UNIQUE COMMENT '权限代码',
    module VARCHAR(30) NOT NULL COMMENT '所属模块',
    description TEXT COMMENT '权限描述',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_permission_code (permission_code),
    INDEX idx_module (module)
) COMMENT '权限表';

-- 创建用户角色关系表
CREATE TABLE user_roles (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '关系ID',
    user_id INT NOT NULL COMMENT '用户ID',
    role_id INT NOT NULL COMMENT '角色ID',
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '分配时间',
    UNIQUE KEY uk_user_role (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_role_id (role_id)
) COMMENT '用户角色关系表';

-- 创建角色权限关系表
CREATE TABLE role_permissions (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '关系ID',
    role_id INT NOT NULL COMMENT '角色ID',
    permission_id INT NOT NULL COMMENT '权限ID',
    granted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '授权时间',
    UNIQUE KEY uk_role_permission (role_id, permission_id),
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES permissions(id) ON DELETE CASCADE,
    INDEX idx_role_id (role_id),
    INDEX idx_permission_id (permission_id)
) COMMENT '角色权限关系表';

-- 创建会员信息表
CREATE TABLE members (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '会员ID',
    user_id INT NOT NULL UNIQUE COMMENT '关联用户ID',
    member_no VARCHAR(20) NOT NULL UNIQUE COMMENT '会员编号',
    member_level ENUM('BRONZE', 'SILVER', 'GOLD') DEFAULT 'BRONZE' COMMENT '会员等级',
    emergency_contact VARCHAR(50) COMMENT '紧急联系人',
    emergency_phone VARCHAR(20) COMMENT '紧急联系电话',
    registration_date DATE NOT NULL COMMENT '注册日期',
    membership_start_date DATE NOT NULL COMMENT '会员开始日期',
    membership_end_date DATE COMMENT '会员到期日期',
    status ENUM('ACTIVE', 'EXPIRED', 'SUSPENDED', 'CANCELLED') DEFAULT 'ACTIVE' COMMENT '会员状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_member_no (member_no),
    INDEX idx_member_level (member_level),
    INDEX idx_status (status)
) COMMENT '会员信息表';

-- 创建会员卡表
CREATE TABLE member_cards (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '卡ID',
    member_id INT NOT NULL COMMENT '关联会员ID',
    card_no VARCHAR(20) NOT NULL UNIQUE COMMENT '卡号',
    card_type ENUM('BASIC', 'VIP', 'SUPER_VIP') DEFAULT 'BASIC' COMMENT '卡类型',
    balance DECIMAL(10,2) DEFAULT 0.00 COMMENT '余额',
    points INT DEFAULT 0 COMMENT '积分',
    issue_date DATE NOT NULL COMMENT '发卡日期',
    expire_date DATE COMMENT '到期日期',
    status ENUM('ACTIVE', 'FROZEN', 'LOST', 'EXPIRED') DEFAULT 'ACTIVE' COMMENT '卡状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE,
    INDEX idx_card_no (card_no),
    INDEX idx_card_type (card_type),
    INDEX idx_status (status)
) COMMENT '会员卡表';

-- 创建教练信息表
CREATE TABLE coaches (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '教练ID',
    user_id INT NOT NULL UNIQUE COMMENT '关联用户ID',
    coach_no VARCHAR(20) NOT NULL UNIQUE COMMENT '教练编号',
    specialties TEXT COMMENT '专业技能',
    experience_years INT DEFAULT 0 COMMENT '工作经验(年)',
    hourly_rate DECIMAL(10,2) DEFAULT 0.00 COMMENT '课时费',
    rating DECIMAL(3,2) DEFAULT 5.00 COMMENT '评分',
    status ENUM('ACTIVE', 'INACTIVE', 'ON_LEAVE') DEFAULT 'ACTIVE' COMMENT '教练状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_coach_no (coach_no),
    INDEX idx_status (status)
) COMMENT '教练信息表';

-- 创建课程类型表
CREATE TABLE course_categories (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '类型ID',
    category_name VARCHAR(50) NOT NULL UNIQUE COMMENT '类型名称',
    description TEXT COMMENT '类型描述',
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE' COMMENT '状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_category_name (category_name),
    INDEX idx_status (status)
) COMMENT '课程类型表';

-- 创建课程表
CREATE TABLE courses (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '课程ID',
    course_name VARCHAR(100) NOT NULL UNIQUE COMMENT '课程名称',
    category_id INT NOT NULL COMMENT '课程类型ID',
    description TEXT COMMENT '课程描述',
    duration INT NOT NULL COMMENT '课程时长(分钟)',
    difficulty_level ENUM('BEGINNER', 'INTERMEDIATE', 'ADVANCED') DEFAULT 'BEGINNER' COMMENT '难度等级',
    price DECIMAL(10,2) DEFAULT 0.00 COMMENT '课程价格',
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE' COMMENT '课程状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (category_id) REFERENCES course_categories(id) ON DELETE CASCADE,
    INDEX idx_course_name (course_name),
    INDEX idx_category_id (category_id),
    INDEX idx_status (status)
) COMMENT '课程表';

-- 创建课程安排表
CREATE TABLE course_schedules (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '安排ID',
    course_id INT NOT NULL COMMENT '课程ID',
    coach_id INT NOT NULL COMMENT '教练ID',
    scheduled_date DATE NOT NULL COMMENT '安排日期',
    start_time TIME NOT NULL COMMENT '开始时间',
    end_time TIME NOT NULL COMMENT '结束时间',
    room_name VARCHAR(50) NOT NULL COMMENT '教室名称',
    max_participants INT DEFAULT 20 COMMENT '最大参与人数',
    current_participants INT DEFAULT 0 COMMENT '当前参与人数',
    status ENUM('SCHEDULED', 'ONGOING', 'COMPLETED', 'CANCELLED') DEFAULT 'SCHEDULED' COMMENT '状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    FOREIGN KEY (coach_id) REFERENCES coaches(id) ON DELETE CASCADE,
    INDEX idx_course_id (course_id),
    INDEX idx_coach_id (coach_id),
    INDEX idx_scheduled_date (scheduled_date),
    INDEX idx_status (status)
) COMMENT '课程安排表';

-- 创建课程预约表
CREATE TABLE course_bookings (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '预约ID',
    member_id INT NOT NULL COMMENT '会员ID',
    schedule_id INT NOT NULL COMMENT '课程安排ID',
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '预约时间',
    attendance_status ENUM('BOOKED', 'ATTENDED', 'ABSENT', 'CANCELLED') DEFAULT 'BOOKED' COMMENT '出勤状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE,
    FOREIGN KEY (schedule_id) REFERENCES course_schedules(id) ON DELETE CASCADE,
    INDEX idx_member_id (member_id),
    INDEX idx_schedule_id (schedule_id),
    INDEX idx_attendance_status (attendance_status)
) COMMENT '课程预约表';

-- 创建设备类型表
CREATE TABLE equipment_categories (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '类型ID',
    category_name VARCHAR(50) NOT NULL UNIQUE COMMENT '类型名称',
    description TEXT COMMENT '类型描述',
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE' COMMENT '状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_category_name (category_name),
    INDEX idx_status (status)
) COMMENT '设备类型表';

-- 创建设备表
CREATE TABLE equipment (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '设备ID',
    equipment_no VARCHAR(20) NOT NULL UNIQUE COMMENT '设备编号',
    equipment_name VARCHAR(100) NOT NULL COMMENT '设备名称',
    category_id INT NOT NULL COMMENT '设备类型ID',
    brand VARCHAR(50) COMMENT '品牌',
    model VARCHAR(50) COMMENT '型号',
    purchase_date DATE COMMENT '采购日期',
    purchase_price DECIMAL(10,2) COMMENT '采购价格',
    location VARCHAR(100) COMMENT '放置位置',
    status ENUM('AVAILABLE', 'IN_USE', 'MAINTENANCE', 'BROKEN', 'RETIRED') DEFAULT 'AVAILABLE' COMMENT '设备状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (category_id) REFERENCES equipment_categories(id) ON DELETE CASCADE,
    INDEX idx_equipment_no (equipment_no),
    INDEX idx_equipment_name (equipment_name),
    INDEX idx_category_id (category_id),
    INDEX idx_status (status)
) COMMENT '设备表';

-- 插入测试数据

-- 插入角色
INSERT INTO roles (role_name, role_code, description) VALUES 
('系统管理员', 'ADMIN', '系统管理员，拥有所有权限'),
('普通用户', 'USER', '普通用户，基础权限'),
('教练', 'COACH', '教练用户，课程管理权限');

-- 插入权限
INSERT INTO permissions (permission_name, permission_code, module, description) VALUES 
('用户管理', 'USER_MANAGE', 'USER', '用户信息的增删改查'),
('角色管理', 'ROLE_MANAGE', 'ROLE', '角色信息的增删改查'),
('权限管理', 'PERMISSION_MANAGE', 'PERMISSION', '权限信息的增删改查'),
('会员管理', 'MEMBER_MANAGE', 'MEMBER', '会员信息的增删改查'),
('教练管理', 'COACH_MANAGE', 'COACH', '教练信息的增删改查'),
('课程管理', 'COURSE_MANAGE', 'COURSE', '课程信息的增删改查'),
('设备管理', 'EQUIPMENT_MANAGE', 'EQUIPMENT', '设备信息的增删改查');

-- 插入测试用户（密码为123456的MD5加密）
INSERT INTO users (username, password, email, phone, real_name, gender, status) VALUES 
('admin', 'e10adc3949ba59abbe56e057f20f883e', 'admin@gym.com', '13800138000', '系统管理员', 'M', 'ACTIVE'),
('user1', 'e10adc3949ba59abbe56e057f20f883e', 'user1@gym.com', '13800138001', '张三', 'M', 'ACTIVE'),
('coach1', 'e10adc3949ba59abbe56e057f20f883e', 'coach1@gym.com', '13800138002', '李教练', 'M', 'ACTIVE');

-- 插入用户角色关系
INSERT INTO user_roles (user_id, role_id) VALUES 
(1, 1), -- admin -> 系统管理员
(2, 2), -- user1 -> 普通用户
(3, 3); -- coach1 -> 教练

-- 插入角色权限关系（管理员拥有所有权限）
INSERT INTO role_permissions (role_id, permission_id) VALUES 
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), -- 管理员所有权限
(2, 4), -- 普通用户只有会员管理权限
(3, 5), (3, 6); -- 教练有教练管理和课程管理权限

-- 插入课程类型
INSERT INTO course_categories (category_name, description) VALUES 
('力量训练', '针对肌肉力量提升的训练课程'),
('有氧运动', '提高心肺功能的有氧运动课程'),
('瑜伽', '身心放松的瑜伽课程'),
('游泳', '全身性有氧运动');

-- 插入设备类型
INSERT INTO equipment_categories (category_name, description) VALUES 
('力量器械', '用于力量训练的器械设备'),
('有氧器械', '用于有氧运动的器械设备'),
('瑜伽用品', '瑜伽练习相关用品'),
('游泳用品', '游泳相关用品');

-- 插入课程
INSERT INTO courses (course_name, category_id, description, duration, difficulty_level, price) VALUES 
('初级力量训练', 1, '适合初学者的力量训练课程', 60, 'BEGINNER', 50.00),
('高级力量训练', 1, '适合有经验学员的力量训练课程', 90, 'ADVANCED', 80.00),
('有氧操', 2, '节奏感强的有氧运动课程', 45, 'INTERMEDIATE', 40.00),
('初级瑜伽', 3, '适合初学者的瑜伽课程', 60, 'BEGINNER', 60.00);

-- 插入设备
INSERT INTO equipment (equipment_no, equipment_name, category_id, brand, model, purchase_date, purchase_price, location, status) VALUES 
('EQ001', '跑步机', 2, '品牌A', 'TM-100', '2024-01-01', 5000.00, '有氧区', 'AVAILABLE'),
('EQ002', '哑铃架', 1, '品牌B', 'DB-200', '2024-01-01', 2000.00, '力量区', 'AVAILABLE'),
('EQ003', '瑜伽垫', 3, '品牌C', 'YG-001', '2024-01-01', 100.00, '瑜伽室', 'AVAILABLE');

-- 插入会员
INSERT INTO members (user_id, member_no, member_level, emergency_contact, emergency_phone, registration_date, membership_start_date, membership_end_date, status) VALUES 
(2, 'M001', 'GOLD', '李四', '13900139000', '2024-01-01', '2024-01-01', '2024-12-31', 'ACTIVE');

-- 插入教练
INSERT INTO coaches (user_id, coach_no, specialties, experience_years, hourly_rate, rating, status) VALUES 
(3, 'C001', '力量训练,有氧运动', 5, 100.00, 4.8, 'ACTIVE');

-- 插入会员卡
INSERT INTO member_cards (member_id, card_no, card_type, balance, points, issue_date, expire_date, status) VALUES 
(1, 'MC001', 'VIP', 1000.00, 100, '2024-01-01', '2024-12-31', 'ACTIVE');

-- 插入课程安排
INSERT INTO course_schedules (course_id, coach_id, scheduled_date, start_time, end_time, room_name, max_participants, current_participants, status) VALUES 
(1, 1, '2024-01-15', '09:00:00', '10:00:00', '力量训练室', 15, 0, 'SCHEDULED'),
(3, 1, '2024-01-15', '14:00:00', '14:45:00', '有氧操室', 20, 0, 'SCHEDULED');

-- 插入课程预约
INSERT INTO course_bookings (member_id, schedule_id, attendance_status) VALUES 
(1, 1, 'BOOKED');

-- 显示创建结果
SELECT '数据库初始化完成！' as message;
SELECT COUNT(*) as user_count FROM users;
SELECT COUNT(*) as role_count FROM roles;
SELECT COUNT(*) as permission_count FROM permissions;
