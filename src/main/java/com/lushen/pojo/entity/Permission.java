package com.lushen.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    private Integer id; // 权限ID
    private String permissionName; // 权限名称
    private String permissionCode; // 权限代码
    private String module; // 所属模块
    private String description; // 权限描述
    private LocalDate createdAt; // 创建时间
}
