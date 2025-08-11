package com.lushen.pojo.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Course {
    private Integer id; // 课程ID
    private String courseName; // 课程名称
    private Integer categoryId; // 课程类型ID
    private String description; // 课程描述
    private Integer duration; // 课程时长(分钟)
    private String difficultyLevel; // 难度等级
    private BigDecimal price; // 课程价格
    private String status; // 课程状态
    private LocalDateTime createdAt; // 创建时间
    private LocalDateTime updatedAt; // 更新时间
}