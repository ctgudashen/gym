package com.lushen.controller;

import com.lushen.common.properties.JwtProperties;
import com.lushen.common.result.Result;
import com.lushen.common.utils.JwtUtil;
import com.lushen.pojo.entity.User;
import com.lushen.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        User user = userService.getById(id);

        return Result.success(user);
    }

/*    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.register(user);
        return Result.success();
    }*/

    @GetMapping("/{id}/roles")
    public Result getRolesByUserId(@PathVariable Integer id) {
        return Result.success(userService.getRolesByUserId(id));
    }

    @GetMapping("/{id}/permissions")
    public Result getPermissionsByUserId(@PathVariable Integer id) {
        return Result.success(userService.getPermissionsByUserId(id));
    }

    /**
     * 为用户分配角色
     *
     * @param userId
     * @param roleIds
     * @return
     */
    @PostMapping("/{userId}/roles")
    public Result assignRoles(@PathVariable Integer userId, @RequestBody List<Integer> roleIds) {
        userService.assignRoles(userId, roleIds);
        return Result.success();
    }
}
