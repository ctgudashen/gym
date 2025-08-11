package com.lushen.service;

import com.lushen.common.result.PageResult;
import com.lushen.pojo.entity.EquipmentCategory;

public interface EquipmentCategoryService {
    PageResult page(String categoryName, String status, Integer pageNum, Integer pageSize);
    EquipmentCategory getById(Integer id);
    void add(EquipmentCategory category);
    void update(EquipmentCategory category);
    void deleteById(Integer id);
}


