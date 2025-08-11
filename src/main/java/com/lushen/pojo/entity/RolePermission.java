package com.lushen.pojo.entity;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RolePermission {
    private Integer id; // 关系ID
    private Integer roleId; // 角色ID
    private Integer permissionId; // 权限ID
    private LocalDate grantedAt; // 授权时间
    private Integer grantedBy; // 授权人ID
}
