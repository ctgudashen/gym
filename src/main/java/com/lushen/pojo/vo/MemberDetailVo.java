package com.lushen.pojo.vo;

import lombok.Data;

/**
 * 会员详情 VO
 */
@Data
public class MemberDetailVo {
    private Integer id;
    private Integer userId;
    private String memberNo;
    private String name;
    private String phone;
    private String email;
    private String memberLevel;
    private String status;
    private String registrationDate;    // yyyy-MM-dd
    private String joinDate;            // membership_start_date
    private String expireDate;          // membership_end_date
}


