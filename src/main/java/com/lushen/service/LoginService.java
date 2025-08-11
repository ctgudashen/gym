package com.lushen.service;

import com.lushen.pojo.dto.UserDto;
import com.lushen.pojo.entity.User;

public interface LoginService {
     User login(UserDto userDto);
     void register(UserDto userDto);
}
