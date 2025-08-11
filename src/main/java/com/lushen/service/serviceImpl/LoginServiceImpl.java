package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.LoginMapper;
import com.lushen.pojo.dto.UserDto;
import com.lushen.pojo.entity.User;
import com.lushen.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public User login(UserDto userDto) {
        String username = userDto.getUsername();
        String password = userDto.getPassword(); // 前端传来的明文密码

        User user = loginMapper.getByUsername(username);

        if (user == null) {
            log.warn("用户不存在: {}", username);
            throw new BaseException("用户不存在");
        }

        // 将前端传来的明文密码进行MD5加密，然后与数据库中的密码比较
        String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
        
        if (!encryptedPassword.equals(user.getPassword())) {
            log.warn("密码错误: {}", username);
            throw new BaseException("密码错误");
        }

        log.info("用户登录成功: {}", username);
        return user;
    }

    @Override
    public void register(UserDto userDto) {
        String username = userDto.getUsername();
        String password = userDto.getPassword();
        String email = userDto.getEmail();
        String phone = userDto.getPhone();
        String realName = userDto.getRealName();

        // 检查用户名是否已存在
        User existingUser = loginMapper.getByUsername(username);
        if (existingUser != null) {
            throw new BaseException("用户名已存在");
        }

        // 创建新用户
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(DigestUtils.md5DigestAsHex(password.getBytes())); // 密码加密存储
        newUser.setEmail(email);
        newUser.setPhone(phone);
        newUser.setRealName(realName);
        newUser.setGender("U"); // 默认未知
        newUser.setStatus("ACTIVE"); // 默认激活状态

        loginMapper.insert(newUser);
        log.info("用户注册成功: {}", username);
    }
}
