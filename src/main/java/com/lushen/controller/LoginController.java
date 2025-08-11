package com.lushen.controller;


import com.lushen.common.properties.JwtProperties;
import com.lushen.common.result.Result;
import com.lushen.common.utils.JwtUtil;
import com.lushen.pojo.dto.UserDto;
import com.lushen.pojo.entity.User;
import com.lushen.pojo.vo.UserVo;
import com.lushen.service.LoginService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@Slf4j
@RestController
public class LoginController {

    @Autowired
    private LoginService loginService;
    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    public Result login(@RequestBody UserDto userDto) {
        log.info("登录信息：{}", userDto);
        User user = loginService.login(userDto);

        Map<String, Object> claims = new HashMap<>();

        claims.put("userId", user.getId());

        String token = JwtUtil.createJWT(jwtProperties.getAdminSecretKey(),
                jwtProperties.getUserTtl(),
                claims);

        UserVo userVo = UserVo.builder()
                .id(user.getId())
                .username(user.getUsername())
                .token(token)
                .build();

        return Result.success(userVo);
    }

    @PostMapping("/user/register")
    public Result register(@RequestBody UserDto userDto) {
        log.info("注册信息：{}", userDto);
        loginService.register(userDto);
        return Result.success("注册成功");
    }
}
