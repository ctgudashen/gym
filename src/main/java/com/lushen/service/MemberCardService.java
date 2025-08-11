package com.lushen.service;

import com.lushen.pojo.entity.MemberCard;
import com.lushen.common.result.PageResult;
import java.math.BigDecimal;
import java.util.List;

public interface MemberCardService {
    
    MemberCard getById(Integer id);
    
    MemberCard getByMemberId(Integer memberId);
    
    MemberCard getByCardNo(String cardNo);
    
    List<MemberCard> getAll();
    
    List<MemberCard> getByStatus(String status);
    
    void add(MemberCard memberCard);
    
    void update(MemberCard memberCard);
    
    void deleteById(Integer id);
    
    // 生成会员卡号
    String generateCardNo();
    
    // 检查会员卡号是否已存在
    boolean isCardNoExists(String cardNo);
    
    // 充值
    void recharge(Integer cardId, BigDecimal amount);
    
    // 消费
    void consume(Integer cardId, BigDecimal amount);
    
    // 挂失
    void reportLoss(Integer cardId);
    
    // 解挂
    void unblock(Integer cardId);

    // 分页
    PageResult page(String cardNo, String memberName, String status, String cardType, Integer pageNum, Integer pageSize);

    // 列表（含会员姓名/编号）
    java.util.List getAllWithMember();
} 