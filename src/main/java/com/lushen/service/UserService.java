package com.lushen.service;

import com.lushen.pojo.entity.User;

import java.util.List;

public interface UserService {
    User getById(Integer id);


    void register(User user);

    List<com.lushen.pojo.entity.Role> getRolesByUserId(Integer userId);

    List<com.lushen.pojo.entity.Permission> getPermissionsByUserId(Integer userId);

    User getByRealName(String realName);

    User getByPhone(String phone);

    /**
     * 为用户分配角色
     *
     * @param userId
     * @param roleIds
     */
    void assignRoles(Integer userId, List<Integer> roleIds);
}
