package com.lushen.service;

import com.lushen.common.result.PageResult;
import com.lushen.pojo.entity.CourseCategory;

public interface CourseCategoryService {
    PageResult page(String categoryName, String status, Integer pageNum, Integer pageSize);
    CourseCategory getById(Integer id);
    void add(CourseCategory category);
    void update(CourseCategory category);
    void deleteById(Integer id);
}


