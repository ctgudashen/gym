package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.Course;
import com.lushen.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * 通过id查询课程
     *
     * @param id
     * @return
     */
    // TODO 不应该返回createAt和updateAt
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Course course = courseService.getById(id);
        if (course == null) {
            return Result.error("课程不存在");
        }
        return Result.success(course);
    }

    /**
     * 通过课程名查询
     * @param courseName
     * @return
     */
    // TODO 后期需要通过名字 课程状态 课程类型id联合查询
    @GetMapping("/name/{courseName}")
    public Result getByCourseName(@PathVariable String courseName) {
        if(courseName == null || courseName.trim().isEmpty()){
            return Result.error("课程名不能为空");
        }

        List<Course> course = courseService.getByCourseName(courseName);

        if (course.isEmpty()){
            return Result.success();
        }

        return Result.success(course);
    }

    /**
     * 查询全部课程
     * @return
     */
    @GetMapping("/list")
    public Result getAll() {
        List<Course> courses = courseService.getAll();
        return Result.success(courses);
    }

    // TODO 后期需要通过名字 课程状态 课程类型id联合查询 未测试
    @GetMapping("/category/{categoryId}")
    public Result getByCategoryId(@PathVariable Integer categoryId) {
        List<Course> courses = courseService.getByCategoryId(categoryId);
        return Result.success(courses);
    }

    // TODO 后期需要通过名字 课程状态 课程类型id联合查询 未测试
    @GetMapping("/status/{status}")
        public Result getByStatus(@PathVariable String status) {
        List<Course> courses = courseService.getByStatus(status);
        return Result.success(courses);
    }

    /**
     * 添加课程
     * @param course
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody Course course) {
        try {
            courseService.add(course);
            return Result.success("课程添加成功");
        } catch (Exception e) {
            log.error("添加课程失败", e);
            return Result.error("添加课程失败: " + e.getMessage());
        }
    }

    //@PutMapping("/update")
    //public Result update(@RequestBody Course course) {
    //    try {
    //        courseService.update(course);
    //        return Result.success("课程更新成功");
    //    } catch (Exception e) {
    //        log.error("更新课程失败", e);
    //        return Result.error("更新课程失败: " + e.getMessage());
    //    }
    //}

    /**
     * 通过id删除课程
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        try {
            courseService.deleteById(id);
            return Result.success("课程删除成功");
        } catch (Exception e) {
            log.error("删除课程失败", e);
            return Result.error("删除课程失败: " + e.getMessage());
        }
    }
} 