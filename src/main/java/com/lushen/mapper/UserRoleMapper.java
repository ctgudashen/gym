package com.lushen.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserRoleMapper {
    /**
     * 为用户分配角色
     *
     * @param userId
     * @param roleIds
     */
    void insert(Integer userId, List<Integer> roleIds);

    /**
     * 根据用户id删除角色
     *
     * @param userId
     */
    void deleteByUserId(Integer userId);
}
