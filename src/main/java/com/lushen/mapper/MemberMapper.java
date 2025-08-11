package com.lushen.mapper;

import com.lushen.pojo.entity.Member;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {
    
    Member getById(Integer id);
    
    Member getByUserId(Integer userId);
    
    Member getByMemberNo(String memberNo);
    
    List<Member> getAll();
    
    List<Member> getByStatus(String status);
    
    int insert(Member member);
    
    int update(Member member);
    
    int deleteById(Integer id);

    java.util.List<com.lushen.pojo.vo.MemberListVo> getAllWithUser();

    com.lushen.pojo.vo.MemberDetailVo getDetailById(Integer id);

    // 分页与条件查询（对齐前端：会员号、等级、状态）
    java.util.List<com.lushen.pojo.vo.MemberListVo> getListByQuery(
            @Param("memberNo") String memberNo,
            @Param("memberLevel") String memberLevel,
            @Param("status") String status,
            @Param("name") String name,
            @Param("phone") String phone,
            @Param("joinStart") String joinStart,
            @Param("joinEnd") String joinEnd,
            @Param("expireStart") String expireStart,
            @Param("expireEnd") String expireEnd,
            @Param("offset") int offset,
            @Param("pageSize") int pageSize
    );

    long countByQuery(
            @Param("memberNo") String memberNo,
            @Param("memberLevel") String memberLevel,
            @Param("status") String status,
            @Param("name") String name,
            @Param("phone") String phone,
            @Param("joinStart") String joinStart,
            @Param("joinEnd") String joinEnd,
            @Param("expireStart") String expireStart,
            @Param("expireEnd") String expireEnd
    );
} 