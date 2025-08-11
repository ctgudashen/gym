package com.lushen.mapper;

import com.lushen.pojo.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PermissionMapper {
    /**
     * 查询所有权限
     *
     * @return
     */
    List<Permission> list();
}
