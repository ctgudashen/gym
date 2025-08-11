package com.lushen.pojo.vo;

import lombok.Data;

/**
 * 会员列表视图对象
 * 对齐前端 MemberList.vue 需要展示的列字段
 */
@Data
public class MemberListVo {
    private Integer id;
    private Integer userId;
    private String memberNo;
    private String name;       // users.real_name
    private String phone;      // users.phone
    private String memberLevel;
    private String status;
    private String joinDate;   // 格式化 membership_start_date
    private String expireDate; // 格式化 membership_end_date
}


