package com.lushen.pojo.dto;

import lombok.Data;

/**
 * 会员新增/更新数据传输对象
 * 前端表单提交的字段：memberNo、name、phone、memberLevel、expireDate、remark
 * 其中 name/phone 用于定位/创建用户或更新用户基本信息
 */
@Data
public class MemberDto {
    private Integer id;            // 编辑时使用
    private String memberNo;       // 会员号
    private String name;           // 用户真实姓名
    private String phone;          // 用户手机号
    private String memberLevel;    // 会员等级
    private String expireDate;     // 到期日期（YYYY-MM-DD）
    private String remark;         // 备注（如有需要，可映射到扩展表，此处先忽略落库）
}


