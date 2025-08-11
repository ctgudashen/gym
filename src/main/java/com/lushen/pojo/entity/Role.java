package com.lushen.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    private Integer id; // 角色ID
    private String roleName; // 角色名称
    private String roleCode; // 角色代码
    private String description; // 角色描述
    private String status; // 角色状态: ACTIVE, INACTIVE
    private LocalDate createdAt; // 创建时间
    private LocalDate updatedAt; // 更新时间
}
