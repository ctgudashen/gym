package com.lushen.service.serviceImpl;

import com.lushen.mapper.PermissionMapper;
import com.lushen.pojo.entity.Permission;
import com.lushen.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {
    @Autowired
    private PermissionMapper permissionMapper;

    /**
     * 查询所有权限
     *
     * @return
     */
    public List<Permission> list() {
        return permissionMapper.list();
    }
}
