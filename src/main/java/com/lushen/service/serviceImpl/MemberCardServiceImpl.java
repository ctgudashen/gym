package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.MemberCardMapper;
import com.lushen.pojo.entity.MemberCard;
import com.lushen.service.MemberCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;
import com.lushen.common.result.PageResult;

@Service
public class MemberCardServiceImpl implements MemberCardService {
    
    @Autowired
    private MemberCardMapper memberCardMapper;
    
    @Override
    public MemberCard getById(Integer id) {
        return memberCardMapper.getById(id);
    }
    
    @Override
    public MemberCard getByMemberId(Integer memberId) {
        return memberCardMapper.getByMemberId(memberId);
    }
    
    @Override
    public MemberCard getByCardNo(String cardNo) {
        return memberCardMapper.getByCardNo(cardNo);
    }
    
    @Override
    public List<MemberCard> getAll() {
        return memberCardMapper.getAll();
    }
    
    @Override
    public List<MemberCard> getByStatus(String status) {
        return memberCardMapper.getByStatus(status);
    }
    
    @Override
    public void add(MemberCard memberCard) {
        // 生成会员卡号
        if (memberCard.getCardNo() == null || memberCard.getCardNo().isEmpty()) {
            memberCard.setCardNo(generateCardNo());
        }
        
        // 设置默认值
        if (memberCard.getCardType() == null) {
            memberCard.setCardType("STANDARD");
        }
        if (memberCard.getBalance() == null) {
            memberCard.setBalance(BigDecimal.ZERO);
        }
        if (memberCard.getStatus() == null) {
            memberCard.setStatus("ACTIVE");
        }
        
        memberCardMapper.insert(memberCard);
    }
    
    @Override
    public void update(MemberCard memberCard) {
        MemberCard existingCard = memberCardMapper.getById(memberCard.getId());
        if (existingCard == null) {
            throw new BaseException("会员卡不存在");
        }
        memberCardMapper.update(memberCard);
    }
    
    @Override
    public void deleteById(Integer id) {
        MemberCard memberCard = memberCardMapper.getById(id);
        if (memberCard == null) {
            throw new BaseException("会员卡不存在");
        }
        memberCardMapper.deleteById(id);
    }
    
    @Override
    public String generateCardNo() {
        String datePrefix = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomSuffix = String.format("%06d", new Random().nextInt(1000000));
        String cardNo = "MC" + datePrefix + randomSuffix;
        
        // 确保编号唯一
        while (isCardNoExists(cardNo)) {
            randomSuffix = String.format("%06d", new Random().nextInt(1000000));
            cardNo = "MC" + datePrefix + randomSuffix;
        }
        
        return cardNo;
    }
    
    @Override
    public boolean isCardNoExists(String cardNo) {
        return memberCardMapper.getByCardNo(cardNo) != null;
    }
    
    @Override
    public void recharge(Integer cardId, BigDecimal amount) {
        MemberCard memberCard = memberCardMapper.getById(cardId);
        if (memberCard == null) {
            throw new BaseException("会员卡不存在");
        }
        
        if (!"ACTIVE".equals(memberCard.getStatus())) {
            throw new BaseException("会员卡状态异常，无法充值");
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BaseException("充值金额必须大于0");
        }
        
        memberCard.setBalance(memberCard.getBalance().add(amount));
        memberCardMapper.update(memberCard);
    }
    
    @Override
    public void consume(Integer cardId, BigDecimal amount) {
        MemberCard memberCard = memberCardMapper.getById(cardId);
        if (memberCard == null) {
            throw new BaseException("会员卡不存在");
        }
        
        if (!"ACTIVE".equals(memberCard.getStatus())) {
            throw new BaseException("会员卡状态异常，无法消费");
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BaseException("消费金额必须大于0");
        }
        
        if (memberCard.getBalance().compareTo(amount) < 0) {
            throw new BaseException("余额不足");
        }
        
        memberCard.setBalance(memberCard.getBalance().subtract(amount));
        memberCardMapper.update(memberCard);
    }
    
    @Override
    public void reportLoss(Integer cardId) {
        MemberCard memberCard = memberCardMapper.getById(cardId);
        if (memberCard == null) {
            throw new BaseException("会员卡不存在");
        }
        
        if ("LOST".equals(memberCard.getStatus())) {
            throw new BaseException("会员卡已挂失");
        }
        
        memberCard.setStatus("LOST");
        memberCardMapper.update(memberCard);
    }
    
    @Override
    public void unblock(Integer cardId) {
        MemberCard memberCard = memberCardMapper.getById(cardId);
        if (memberCard == null) {
            throw new BaseException("会员卡不存在");
        }
        
        if (!"LOST".equals(memberCard.getStatus())) {
            throw new BaseException("会员卡未挂失，无需解挂");
        }
        
        memberCard.setStatus("ACTIVE");
        memberCardMapper.update(memberCard);
    }

    @Override
    public PageResult page(String cardNo, String memberName, String status, String cardType, Integer pageNum, Integer pageSize) {
        int safePageNum = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int safePageSize = (pageSize == null || pageSize < 1) ? 10 : pageSize;
        int offset = (safePageNum - 1) * safePageSize;
        // 分页查询会员卡列表（包含会员信息）
        java.util.List<com.lushen.pojo.vo.MemberCardListVo> records = memberCardMapper.page(cardNo, status, cardType, offset, safePageSize);
        long total = memberCardMapper.count(cardNo, status, cardType);
        return new PageResult(total, records);
    }

    @Override
    public java.util.List getAllWithMember() {
        return memberCardMapper.getAllWithMember();
    }
} 