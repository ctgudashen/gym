package com.lushen.pojo.dto;

import lombok.Data;

/**
 * 会员查询 DTO（如后续扩展分页/条件查询，可直接使用）
 */
@Data
public class MemberQueryDto {
    private String memberNo;
    private String memberLevel;
    private String status;
    private Integer pageNum;   // 预留
    private Integer pageSize;  // 预留
}


