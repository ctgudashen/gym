package com.lushen.mapper;

import com.lushen.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Insert("insert into users(username, password, sex, tel, create_time, update_time) values(#{username}, #{password}, #{sex}, #{tel}, #{createTime}, #{updateTime})")
    int insertUser(User user);

    @Select("select * from users where username = #{username}")
    User getByUsername(String username);

    @Select("SELECT r.* FROM role r JOIN user_role ur ON r.id = ur.rId WHERE ur.uId = #{userId}")
    java.util.List<com.lushen.pojo.entity.Role> getRolesByUserId(Integer userId);

    @Select("SELECT p.* FROM permission p JOIN role_permission rp ON p.id = rp.pId JOIN user_role ur ON rp.rId = ur.rId WHERE ur.uId = #{userId}")
    java.util.List<com.lushen.pojo.entity.Permission> getPermissionsByUserId(Integer userId);

    @Select("select * from users where id = #{id}")
    User getById(Integer id);

    // 通过真实姓名精准查询（可能不唯一，建议结合手机号使用）
    @Select("select * from users where real_name = #{realName}")
    User getByRealName(String realName);

    // 通过手机号精准查询
    @Select("select * from users where phone = #{phone}")
    User getByPhone(String phone);
}
