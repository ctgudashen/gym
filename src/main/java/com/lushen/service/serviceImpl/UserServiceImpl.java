package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.UserMapper;
import com.lushen.mapper.UserRoleMapper;
import com.lushen.pojo.entity.Permission;
import com.lushen.pojo.entity.Role;
import com.lushen.pojo.entity.User;
import com.lushen.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public User getById(Integer id) {
        return userMapper.getById(id);
    }

    @Override
    public void register(User user) {
        // 用户名唯一性校验
        if (userMapper.getByUsername(user.getUsername()) != null) {
            throw new BaseException("用户名已存在");
        }
        // 密码加密（MD5）
        user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userMapper.insertUser(user);
    }

    @Override
    public java.util.List<com.lushen.pojo.entity.Role> getRolesByUserId(Integer userId) {
        return userMapper.getRolesByUserId(userId);
    }

    @Override
    public java.util.List<com.lushen.pojo.entity.Permission> getPermissionsByUserId(Integer userId) {
        return userMapper.getPermissionsByUserId(userId);
    }

    @Override
    public User getByRealName(String realName) {
        return userMapper.getByRealName(realName);
    }

    @Override
    public User getByPhone(String phone) {
        return userMapper.getByPhone(phone);
    }

    /**
     * 为用户分配角色
     *
     * @param userId
     * @param roleIds
     */
    @Transactional
    public void assignRoles(Integer userId, List<Integer> roleIds) {
        userRoleMapper.deleteByUserId(userId);
        if (roleIds != null && !roleIds.isEmpty()) {
            userRoleMapper.insert(userId, roleIds);
        }
    }
}
