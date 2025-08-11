package com.lushen.pojo.dto;

import lombok.Data;

/**
 * 会员创建 DTO
 */
@Data
public class MemberCreateDto {
    private String memberNo;       // 可选；未提供时后端生成
    private String name;           // 用户真实姓名，用于解析用户
    private String phone;          // 用户手机号，用于解析用户（优先）
    private String memberLevel;    // 会员等级
    private String expireDate;     // 到期日期（YYYY-MM-DD）
    private String remark;         // 备注（预留）
}


