package com.lushen.mapper;

import com.lushen.pojo.entity.CourseCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseCategoryMapper {

    CourseCategory getById(Integer id);

    List<CourseCategory> getPage(
            @Param("categoryName") String categoryName,
            @Param("status") String status,
            @Param("offset") int offset,
            @Param("pageSize") int pageSize
    );

    long countByQuery(
            @Param("categoryName") String categoryName,
            @Param("status") String status
    );

    int insert(CourseCategory category);

    int update(CourseCategory category);

    int deleteById(Integer id);
}


