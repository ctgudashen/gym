package com.lushen.pojo.vo;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MemberCardListVo {
    private Integer id;
    private Integer memberId;
    private String memberName;   // users.real_name
    private String memberNo;     // members.member_no
    private String cardNo;
    private String cardType;
    private BigDecimal balance;
    private Integer points;
    private String issueDate;    // yyyy-MM-dd
    private String expireDate;   // yyyy-MM-dd
    private String status;
}


