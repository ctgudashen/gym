package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.Permission;
import com.lushen.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/permissions")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 查询所有权限
     *
     * @return
     */
    @GetMapping
    public Result<List<Permission>> list() {
        List<Permission> list = permissionService.list();
        return Result.success(list);
    }
}
