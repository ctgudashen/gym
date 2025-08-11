package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.MemberMapper;
import com.lushen.pojo.entity.Member;
import com.lushen.pojo.entity.User;
import com.lushen.pojo.dto.MemberDto;
import com.lushen.service.MemberService;
import com.lushen.service.UserService;
import com.lushen.pojo.dto.MemberCreateDto;
import com.lushen.pojo.dto.MemberUpdateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;
import org.apache.ibatis.exceptions.TooManyResultsException;
import com.lushen.common.result.PageResult;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberMapper memberMapper;
    
    @Autowired
    private UserService userService;
    
    @Override
    public Member getById(Integer id) {
        return memberMapper.getById(id);
    }
    
    @Override
    public Member getByUserId(Integer userId) {
        return memberMapper.getByUserId(userId);
    }
    
    @Override
    public Member getByMemberNo(String memberNo) {
        return memberMapper.getByMemberNo(memberNo);
    }
    
    @Override
    public List<Member> getAll() {
        return memberMapper.getAll();
    }
    
    @Override
    public List<Member> getByStatus(String status) {
        return memberMapper.getByStatus(status);
    }
    
    @Override
    public void add(Member member) {
        // 若未传 userId，尝试通过姓名/手机号解析用户
        if (member.getUserId() == null) {
            User resolved = null;
            if (member.getTransientPhone() != null && !member.getTransientPhone().isEmpty()) {
                resolved = userService.getByPhone(member.getTransientPhone());
            }
            if (resolved == null && member.getTransientRealName() != null && !member.getTransientRealName().isEmpty()) {
                try {
                    resolved = userService.getByRealName(member.getTransientRealName());
                } catch (TooManyResultsException e) {
                    throw new BaseException("存在重名用户，请提供手机号以精确匹配");
                }
            }
            if (resolved == null) {
                throw new BaseException("未找到匹配的用户，请先注册实名账号");
            }
            member.setUserId(resolved.getId());
        }

        // 校验用户是否存在
        User user = userService.getById(member.getUserId());
        if (user == null) {
            throw new BaseException("用户不存在");
        }

        // 校验该用户是否已是会员，避免重复添加
        if (memberMapper.getByUserId(member.getUserId()) != null) {
            throw new BaseException("该用户已是会员");
        }

        // 生成会员编号
        if (member.getMemberNo() == null || member.getMemberNo().isEmpty()) {
            member.setMemberNo(generateMemberNo());
        }

        

        // 设置默认值
        if (member.getMemberLevel() == null) {
            member.setMemberLevel("BRONZE");
        }
        if (member.getStatus() == null) {
            member.setStatus("ACTIVE");
        }
        if (member.getRegistrationDate() == null) {
            member.setRegistrationDate(LocalDate.now());
        }
        if (member.getMembershipStartDate() == null) {
            member.setMembershipStartDate(LocalDate.now());
        }
        
        memberMapper.insert(member);
    }

    @Override
    public void addByDto(MemberDto dto) {
        Member member = new Member();
        member.setMemberNo(dto.getMemberNo());
        member.setMemberLevel(dto.getMemberLevel());
        // 通过 phone/name 解析用户
        if (dto.getPhone() != null && !dto.getPhone().isEmpty()) {
            User u = userService.getByPhone(dto.getPhone());
            if (u == null && dto.getName() != null && !dto.getName().isEmpty()) {
                // 简化：若不存在用户，可抛错提示先注册；也可在此创建用户
                throw new BaseException("未找到匹配的用户，请先注册实名账号");
            }
            if (u != null) {
                member.setUserId(u.getId());
            }
        }
        if (member.getUserId() == null && dto.getName() != null && !dto.getName().isEmpty()) {
            try {
                User u2 = userService.getByRealName(dto.getName());
                if (u2 != null) {
                    member.setUserId(u2.getId());
                }
            } catch (org.apache.ibatis.exceptions.TooManyResultsException e) {
                throw new BaseException("存在重名用户，请提供手机号以精确匹配");
            }
        }

        if (member.getUserId() == null) {
            throw new BaseException("未找到匹配的用户，请先注册实名账号");
        }

        // 设置到期日期
        if (dto.getExpireDate() != null && !dto.getExpireDate().isEmpty()) {
            member.setMembershipEndDate(LocalDate.parse(dto.getExpireDate()));
        }

        // 其他默认字段
        if (member.getMemberNo() == null || member.getMemberNo().isEmpty()) {
            member.setMemberNo(generateMemberNo());
        }
        if (member.getStatus() == null) {
            member.setStatus("ACTIVE");
        }
        if (member.getRegistrationDate() == null) {
            member.setRegistrationDate(LocalDate.now());
        }
        if (member.getMembershipStartDate() == null) {
            member.setMembershipStartDate(LocalDate.now());
        }

        memberMapper.insert(member);
    }
    
    @Override
    public void update(Member member) {
        Member existingMember = memberMapper.getById(member.getId());
        if (existingMember == null) {
            throw new BaseException("会员不存在");
        }
        memberMapper.update(member);
    }

    @Override
    public void updateByDto(MemberDto dto) {
        if (dto.getId() == null) {
            throw new BaseException("缺少会员ID");
        }
        Member existing = memberMapper.getById(dto.getId());
        if (existing == null) {
            throw new BaseException("会员不存在");
        }
        // 允许更新等级与到期时间
        if (dto.getMemberLevel() != null && !dto.getMemberLevel().isEmpty()) {
            existing.setMemberLevel(dto.getMemberLevel());
        }
        if (dto.getExpireDate() != null && !dto.getExpireDate().isEmpty()) {
            existing.setMembershipEndDate(LocalDate.parse(dto.getExpireDate()));
        }
        memberMapper.update(existing);
    }
    
    @Override
    public void deleteById(Integer id) {
        Member member = memberMapper.getById(id);
        if (member == null) {
            throw new BaseException("会员不存在");
        }
        memberMapper.deleteById(id);
    }
    
    @Override
    public String generateMemberNo() {
        String datePrefix = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomSuffix = String.format("%04d", new Random().nextInt(10000));
        String memberNo = "M" + datePrefix + randomSuffix;
        
        // 确保编号唯一
        while (isMemberNoExists(memberNo)) {
            randomSuffix = String.format("%04d", new Random().nextInt(10000));
            memberNo = "M" + datePrefix + randomSuffix;
        }
        
        return memberNo;
    }
    
    @Override
    public boolean isMemberNoExists(String memberNo) {
        return memberMapper.getByMemberNo(memberNo) != null;
    }

    @Override
    public java.util.List<com.lushen.pojo.vo.MemberListVo> getAllWithUser() {
        return memberMapper.getAllWithUser();
    }

    // 额外的细粒度创建/更新实现（简单委托给现有 DTO 逻辑）
    @Override
    public void add(MemberCreateDto dto) {
        MemberDto bridge = new MemberDto();
        bridge.setMemberNo(dto.getMemberNo());
        bridge.setName(dto.getName());
        bridge.setPhone(dto.getPhone());
        bridge.setMemberLevel(dto.getMemberLevel());
        bridge.setExpireDate(dto.getExpireDate());
        bridge.setRemark(dto.getRemark());
        addByDto(bridge);
    }

    @Override
    public void update(MemberUpdateDto dto) {
        MemberDto bridge = new MemberDto();
        bridge.setId(dto.getId());
        bridge.setMemberLevel(dto.getMemberLevel());
        bridge.setExpireDate(dto.getExpireDate());
        bridge.setRemark(dto.getRemark());
        updateByDto(bridge);
    }

    @Override
    public com.lushen.pojo.vo.MemberDetailVo getDetailById(Integer id) {
        return memberMapper.getDetailById(id);
    }

    @Override
    public PageResult getPage(String memberNo, String memberLevel, String status,
                              String name, String phone,
                              String joinStart, String joinEnd,
                              String expireStart, String expireEnd,
                              Integer pageNum, Integer pageSize) {
        int safePageNum = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int safePageSize = (pageSize == null || pageSize < 1) ? 10 : pageSize;
        int offset = (safePageNum - 1) * safePageSize;

        java.util.List<com.lushen.pojo.vo.MemberListVo> records = memberMapper.getListByQuery(
                memberNo, memberLevel, status, name, phone,
                joinStart, joinEnd, expireStart, expireEnd, offset, safePageSize
        );
        long total = memberMapper.countByQuery(
                memberNo, memberLevel, status, name, phone,
                joinStart, joinEnd, expireStart, expireEnd
        );
        return new PageResult(total, records);
    }
} 