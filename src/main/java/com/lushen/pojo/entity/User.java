package com.lushen.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Integer id; // 用户ID
    private String username; // 用户名
    private String password; // 密码(加密存储)
    private String email; // 邮箱
    private String phone; // 手机号
    private String realName; // 真实姓名
    private String gender; // 性别:M-男,F-女,U-未知
    private LocalDateTime birthDate; // 出生日期
    private String avatarUrl; // 头像URL
    private String status; // 账户状态: ACTIVE, INACTIVE, LOCKED
    private LocalDateTime lastLoginTime; // 最后登录时间
    private LocalDateTime createdAt; // 创建时间
    private LocalDateTime updatedAt; // 更新时间
}
