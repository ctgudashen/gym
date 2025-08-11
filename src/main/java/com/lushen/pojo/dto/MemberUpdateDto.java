package com.lushen.pojo.dto;

import lombok.Data;

/**
 * 会员更新 DTO
 */
@Data
public class MemberUpdateDto {
    private Integer id;            // 必填
    private String memberLevel;    // 可选
    private String expireDate;     // 可选（YYYY-MM-DD）
    private String remark;         // 预留
}


