package com.lushen.pojo.entity;

import lombok.Data;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class Member {
    private Integer id; // 会员ID
    private Integer userId; // 关联用户ID
    private String memberNo; // 会员编号
    private String memberLevel; // 会员等级
    private String emergencyContact; // 紧急联系人
    private String emergencyPhone; // 紧急联系电话
    private LocalDate registrationDate; // 注册日期
    private LocalDate membershipStartDate; // 会员开始日期
    private LocalDate membershipEndDate; // 会员到期日期
    private String status; // 会员状态
    private LocalDate createdAt; // 创建时间
    private LocalDate updatedAt; // 更新时间

    // 以下字段仅用于前端传参便捷映射（不持久化，不参与SQL）
    // 前端可能传 name/realName 与 phone，用于后端解析 userId
    @JsonProperty("name")
    @JsonAlias({"realName"})
    private String transientRealName;

    @JsonProperty("phone")
    private String transientPhone;
}