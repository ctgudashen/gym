package com.lushen.pojo.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class Equipment {
    private Integer id; // 器材ID
    private String equipmentNo; // 器材编号
    private String equipmentName; // 器材名称
    private Integer categoryId; // 器材类型ID
    private String brand; // 品牌
    private String model; // 型号
    private LocalDate purchaseDate; // 采购日期
    private BigDecimal purchasePrice; // 采购价格
    private String location; // 放置位置
    private String status; // 器材状态
    private LocalDate createdAt; // 创建时间
    private LocalDate updatedAt; // 更新时间
}