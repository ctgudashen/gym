package com.lushen.pojo.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MemberCard {
    private Integer id; // 会员卡ID
    private Integer memberId; // 会员ID
    private String cardNo; // 卡号
    private String cardType; // 卡类型
    private BigDecimal balance; // 余额
    private Integer points; // 积分
    private LocalDate issueDate; // 发卡日期
    private LocalDate expireDate; // 到期日期
    private String status; // 卡状态
    private LocalDate createdAt; // 创建时间
    private LocalDate updatedAt; // 更新时间
}