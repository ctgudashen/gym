package com.lushen.mapper;

import com.lushen.pojo.entity.CourseCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CategoryMapper {

    @Select("select * from course_categories where id = #{categoryId}")
    CourseCategory getByCategoryId(Integer categoryId);
}
