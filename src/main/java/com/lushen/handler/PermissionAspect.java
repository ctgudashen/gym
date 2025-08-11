package com.lushen.handler;

import com.lushen.common.annotation.RequiresPermission;
import com.lushen.common.exception.NoPermissionException;
import com.lushen.common.utils.JwtUtil;
import com.lushen.pojo.entity.Permission;
import com.lushen.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

@Aspect
@Component
public class PermissionAspect {
    @Autowired
    private UserService userService;

    @Around("@annotation(com.lushen.common.annotation.RequiresPermission)")
    public Object checkPermission(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            throw new NoPermissionException("未登录或token缺失");
        }
        Map<String, Object> claims = JwtUtil.parseJWT("lushen" ,token);
        Integer userId = (Integer) claims.get("userId");
        if (userId == null) {
            throw new NoPermissionException("token无效");
        }
        // 获取方法上的权限注解
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        RequiresPermission rp = method.getAnnotation(RequiresPermission.class);
        String required = rp.value();
        // 查询用户权限
        List<Permission> permissions = userService.getPermissionsByUserId(userId);
        boolean has = permissions.stream().anyMatch(p -> required.equals(p.getPermissionName()));
        if (!has) {
            throw new NoPermissionException("无权限访问");
        }
        return joinPoint.proceed();
    }
}