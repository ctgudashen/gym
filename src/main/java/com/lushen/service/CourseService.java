package com.lushen.service;

import com.lushen.pojo.entity.Course;
import java.util.List;

public interface CourseService {
    
    Course getById(Integer id);
    
    List<Course> getByCourseName(String courseName);
    
    List<Course> getAll();
    
    List<Course> getByCategoryId(Integer categoryId);
    
    List<Course> getByStatus(String status);
    
    void add(Course course);
    
    //void update(Course course);
    
    void deleteById(Integer id);
    
    // 检查课程名称是否已存在
    boolean isCourseNameExists(String courseName);
} 