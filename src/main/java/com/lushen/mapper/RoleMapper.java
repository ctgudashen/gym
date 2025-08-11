package com.lushen.mapper;

import com.lushen.pojo.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Set;

@Mapper
public interface RoleMapper {
    /**
     * 根据用户id查询角色
     *
     * @param userId
     * @return
     */
    @Select("select r.role_code from roles r, user_roles ur where r.id = ur.role_id and ur.user_id = #{userId}")
    Set<String> getByUserId(Long userId);

    /**
     * 查询所有角色
     * @return
     */
    List<Role> list();
}
