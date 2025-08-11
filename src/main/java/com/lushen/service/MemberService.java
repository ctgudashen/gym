package com.lushen.service;

import com.lushen.pojo.entity.Member;
import com.lushen.pojo.dto.MemberDto;
import com.lushen.pojo.dto.MemberCreateDto;
import com.lushen.pojo.dto.MemberUpdateDto;
import com.lushen.common.result.PageResult;
import java.util.List;

public interface MemberService {
    
    Member getById(Integer id);
    
    Member getByUserId(Integer userId);
    
    Member getByMemberNo(String memberNo);
    
    List<Member> getAll();
    
    List<Member> getByStatus(String status);
    
    void add(Member member);
    
    void update(Member member);
    
    void deleteById(Integer id);
    
    // 生成会员编号
    String generateMemberNo();
    
    // 检查会员编号是否已存在
    boolean isMemberNoExists(String memberNo);

    // 连表返回用户基本信息的会员列表
    java.util.List<com.lushen.pojo.vo.MemberListVo> getAllWithUser();

    // 使用 DTO 新增/更新（方便从 name/phone 解析用户并设置到期日期等）
    void addByDto(MemberDto dto);
    void updateByDto(MemberDto dto);

    // 更细粒度的创建/更新 DTO（如需要与表单区分）
    void add(MemberCreateDto dto);
    void update(MemberUpdateDto dto);

    // 详情
    com.lushen.pojo.vo.MemberDetailVo getDetailById(Integer id);

    // 分页搜索
    PageResult getPage(
            String memberNo,
            String memberLevel,
            String status,
            String name,
            String phone,
            String joinStart,
            String joinEnd,
            String expireStart,
            String expireEnd,
            Integer pageNum,
            Integer pageSize
    );
} 