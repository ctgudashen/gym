package com.lushen.service;

import com.lushen.pojo.entity.Role;

import java.util.List;

public interface RoleService {
    /**
     * 查询所有角色
     *
     * @return
     */
    List<Role> list();
}
