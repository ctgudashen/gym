package com.lushen.mapper;

import com.lushen.pojo.entity.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

@Mapper
public interface CourseMapper {

    @Select("SELECT * FROM courses WHERE id = #{id}")
    Course getById(Integer id);

    @Select("SELECT * FROM courses WHERE course_name like concat('%', #{courseName}, '%') ")
    List<Course> getByCourseName(String courseName);

    // 新增：精确检查课程名称是否存在
    @Select("SELECT * FROM courses WHERE course_name = #{courseName}")
    Course getByCourseNameExact(String courseName);

    @Select("SELECT * FROM courses")
    List<Course> getAll();

    @Select("SELECT * FROM courses WHERE category_id = #{categoryId}")
    List<Course> getByCategoryId(Integer categoryId);

    @Select("SELECT * FROM courses WHERE status = #{status}")
    List<Course> getByStatus(String status);

    @Insert("INSERT INTO courses(course_name, category_id, description, duration, difficulty_level, price, status, created_at, updated_at) VALUES(#{courseName}, #{categoryId}, #{description}, #{duration}, #{difficultyLevel}, #{price}, #{status}, now(), now())")
    int insert(Course course);

    @Update("UPDATE courses SET course_name = #{courseName}, category_id = #{categoryId}, description = #{description}, duration = #{duration}, difficulty_level = #{difficultyLevel}, price = #{price}, status = #{status} WHERE id = #{id}")
    int update(Course course);

    @Delete("DELETE FROM courses WHERE id = #{id}")
    int deleteById(Integer id);
} 