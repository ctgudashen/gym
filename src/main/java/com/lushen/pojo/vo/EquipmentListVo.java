package com.lushen.pojo.vo;

import lombok.Data;

@Data
public class EquipmentListVo {
    private Integer id;
    private String equipmentNo;
    private String name;           // equipment.equipment_name
    private Integer categoryId;
    private String categoryName;   // equipment_categories.category_name
    private String brand;
    private String model;
    private String location;
    private String status;
    private String purchaseDate;       // yyyy-MM-dd
    private String lastMaintenanceDate; // 预留：当前表无该列，SQL中返回 NULL AS lastMaintenanceDate
}


