package com.lushen.mapper;

import com.lushen.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LoginMapper {
    
    @Select("select * from users where username = #{username}")
    User getByUsername(String username);

    @Insert("INSERT INTO users (username, password, email, phone, real_name, gender, status, created_at, updated_at) " +
            "VALUES (#{username}, #{password}, #{email}, #{phone}, #{realName}, #{gender}, #{status}, NOW(), NOW())")
    void insert(User user);

}
