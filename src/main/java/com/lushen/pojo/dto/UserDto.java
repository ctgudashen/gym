package com.lushen.pojo.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserDto implements Serializable {
    private String username;
    private String password;
    private String email;
    private String phone;
    private String realName;
    private String role; // USER, COACH, ADMIN
}
