package com.lushen.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CoachListVo {
    private Integer id;
    private Integer userId;
    private String coachNo;
    private String name;      // 来自 users.real_name
    private String phone;     // 来自 users.phone
    private String email;     // 来自 users.email
    private String specialty; // 来自 coaches.specialties（取别名）
    private Integer experienceYears;
    private LocalDateTime hireDate;
    private BigDecimal hourlyRate;
    private BigDecimal rating;
    private String status;
}


