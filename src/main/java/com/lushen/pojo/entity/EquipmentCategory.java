package com.lushen.pojo.entity;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EquipmentCategory {
    private Integer id; // 器材类型ID
    private String categoryName; // 类型名称
    private String description; // 类型描述
    private String status; // 状态
    private LocalDate createdAt; // 创建时间
}