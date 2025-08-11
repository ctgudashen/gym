package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.CategoryMapper;
import com.lushen.mapper.CourseMapper;
import com.lushen.pojo.entity.Course;
import com.lushen.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    @Value("${course.default.difficultyLevel}")
    private String difficultyLevel;

    @Value("${course.default.status}")
    private String status;

    @Override
    public Course getById(Integer id) {
        return courseMapper.getById(id);
    }

    @Override
    public List<Course> getByCourseName(String courseName) {
        return courseMapper.getByCourseName(courseName);
    }

    @Override
    public List<Course> getAll() {
        return courseMapper.getAll();
    }

    @Override
    public List<Course> getByCategoryId(Integer categoryId) {
        return courseMapper.getByCategoryId(categoryId);
    }

    @Override
    public List<Course> getByStatus(String status) {
        return courseMapper.getByStatus(status);
    }

    @Override
    public void add(Course course) {
        // 检查课程名称是否已存在
        if (isCourseNameExists(course.getCourseName())) {
            throw new BaseException("课程名称已存在");
        }

        if (categoryMapper.getByCategoryId(course.getCategoryId()) == null) {
            throw new BaseException("该课程种类id不存在，请重新输入");
        }

        if (course.getDifficultyLevel() == null) {
            course.setDifficultyLevel(difficultyLevel);
        }
        if (course.getStatus() == null) {
            course.setStatus(status);
        }

        courseMapper.insert(course);
    }

    // FIXME 方法使用错误
    //@Override
    //public void update(Course course) {
    //    Course existingCourse = courseMapper.getById(course.getId());
    //    if (existingCourse == null) {
    //        throw new BaseException("课程不存在");
    //    }
    //
    //    // 检查课程名称是否重复（排除自己）
    //    Course courseWithSameName = courseMapper.getByCourseName(course.getCourseName());
    //    if (courseWithSameName != null && !courseWithSameName.getId().equals(course.getId())) {
    //        throw new BaseException("课程名称已存在");
    //    }
    //
    //    courseMapper.update(course);
    //}

    @Override
    public void deleteById(Integer id) {
        Course course = courseMapper.getById(id);



        if (course == null) {
            throw new BaseException("课程不存在");
        }
        courseMapper.deleteById(id);
    }

    @Override
    public boolean isCourseNameExists(String courseName) {
        return courseMapper.getByCourseNameExact(courseName) != null;
    }
} 