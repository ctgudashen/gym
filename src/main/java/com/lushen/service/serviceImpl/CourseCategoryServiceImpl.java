package com.lushen.service.serviceImpl;

import com.lushen.common.result.PageResult;
import com.lushen.mapper.CourseCategoryMapper;
import com.lushen.pojo.entity.CourseCategory;
import com.lushen.service.CourseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseCategoryServiceImpl implements CourseCategoryService {

    @Autowired
    private CourseCategoryMapper categoryMapper;

    @Override
    public PageResult page(String categoryName, String status, Integer pageNum, Integer pageSize) {
        int safePageNum = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int safePageSize = (pageSize == null || pageSize < 1) ? 10 : pageSize;
        int offset = (safePageNum - 1) * safePageSize;
        List<CourseCategory> list = categoryMapper.getPage(categoryName, status, offset, safePageSize);
        long total = categoryMapper.countByQuery(categoryName, status);
        return new PageResult(total, list);
    }

    @Override
    public CourseCategory getById(Integer id) {
        return categoryMapper.getById(id);
    }

    @Override
    public void add(CourseCategory category) {
        categoryMapper.insert(category);
    }

    @Override
    public void update(CourseCategory category) {
        categoryMapper.update(category);
    }

    @Override
    public void deleteById(Integer id) {
        categoryMapper.deleteById(id);
    }
}


