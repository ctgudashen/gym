package com.lushen.pojo.entity;

import lombok.Data;
import java.time.LocalDate;

@Data
public class UserRole {
    private Integer id; // 关系ID
    private Integer userId; // 用户ID
    private Integer roleId; // 角色ID
    private LocalDate assignedAt; // 分配时间
    private Integer assignedBy; // 分配人ID
}
