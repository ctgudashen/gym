package com.lushen.pojo.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class Coach {
    private Integer id; // 教练ID
    private Integer userId; // 关联用户ID
    private String coachNo; // 教练编号
    private String specialties; // 专业技能
    private Integer experienceYears; // 工作经验年数
    private BigDecimal hourlyRate; // 课时费
    private BigDecimal rating; // 评分
    private String status; // 状态
    private LocalDate createdAt; // 创建时间
    private LocalDate updatedAt; // 更新时间

    // 以下字段仅用于前端传参便捷映射（不持久化，不参与SQL）
    @JsonProperty("name")
    @JsonAlias({"realName"})
    private String transientRealName;

    @JsonProperty("phone")
    private String transientPhone;
}