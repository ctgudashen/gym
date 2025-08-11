package com.lushen.service.serviceImpl;

import com.lushen.common.result.PageResult;
import com.lushen.mapper.EquipmentCategoryMapper;
import com.lushen.pojo.entity.EquipmentCategory;
import com.lushen.service.EquipmentCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentCategoryServiceImpl implements EquipmentCategoryService {

    @Autowired
    private EquipmentCategoryMapper categoryMapper;

    @Override
    public PageResult page(String categoryName, String status, Integer pageNum, Integer pageSize) {
        int safePageNum = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int safePageSize = (pageSize == null || pageSize < 1) ? 10 : pageSize;
        int offset = (safePageNum - 1) * safePageSize;
        List<EquipmentCategory> list = categoryMapper.getPage(categoryName, status, offset, safePageSize);
        long total = categoryMapper.countByQuery(categoryName, status);
        return new PageResult(total, list);
    }

    @Override
    public EquipmentCategory getById(Integer id) {
        return categoryMapper.getById(id);
    }

    @Override
    public void add(EquipmentCategory category) {
        categoryMapper.insert(category);
    }

    @Override
    public void update(EquipmentCategory category) {
        categoryMapper.update(category);
    }

    @Override
    public void deleteById(Integer id) {
        categoryMapper.deleteById(id);
    }
}


