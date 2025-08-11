package com.lushen.service;

import com.lushen.pojo.entity.Permission;

import java.util.List;

public interface PermissionService {
    /**
     * 查询所有权限
     *
     * @return
     */
    List<Permission> list();
}
