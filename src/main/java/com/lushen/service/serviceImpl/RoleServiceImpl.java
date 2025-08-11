package com.lushen.service.serviceImpl;

import com.lushen.mapper.RoleMapper;
import com.lushen.pojo.entity.Role;
import com.lushen.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleMapper roleMapper;

    /**
     * 查询所有角色
     *
     * @return
     */
    public List<Role> list() {
        return roleMapper.list();
    }
}
