package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.Role;
import com.lushen.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {
    @Autowired
    private RoleService roleService;

    /**
     * 查询所有角色
     *
     * @return
     */
    @GetMapping
    public Result<List<Role>> list() {
        List<Role> list = roleService.list();
        return Result.success(list);
    }
}
