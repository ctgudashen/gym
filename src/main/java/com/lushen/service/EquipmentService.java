package com.lushen.service;

import com.lushen.pojo.entity.Equipment;
import java.util.List;

public interface EquipmentService {
    
    Equipment getById(Integer id);
    
    Equipment getByEquipmentNo(String equipmentNo);
    
    List<Equipment> getAll();
    java.util.List<com.lushen.pojo.vo.EquipmentListVo> getAllWithCategory();
    
    List<Equipment> getByCategoryId(Integer categoryId);
    
    List<Equipment> getByStatus(String status);
    
    List<Equipment> getByLocation(String location);
    
    void add(Equipment equipment);
    
    void update(Equipment equipment);
    
    void deleteById(Integer id);
    
    // 生成器材编号
    String generateEquipmentNo();
    
    // 检查器材编号是否已存在
    boolean isEquipmentNoExists(String equipmentNo);
} 