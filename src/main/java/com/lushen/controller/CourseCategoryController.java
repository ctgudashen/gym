package com.lushen.controller;

import com.lushen.common.result.PageResult;
import com.lushen.common.result.Result;
import com.lushen.pojo.entity.CourseCategory;
import com.lushen.service.CourseCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/course-category")
public class CourseCategoryController {

    @Autowired
    private CourseCategoryService categoryService;

    // 分页列表（与前端期望字段对齐）
    @GetMapping("/page")
    public Result<PageResult> page(@RequestParam(required = false) String categoryName,
                                   @RequestParam(required = false) String status,
                                   @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                   @RequestParam(required = false, defaultValue = "10") Integer pageSize) {
        return Result.success(categoryService.page(categoryName, status, pageNum, pageSize));
    }

    @GetMapping("/{id}")
    public Result<CourseCategory> getById(@PathVariable Integer id) {
        CourseCategory cc = categoryService.getById(id);
        return cc == null ? Result.error("课程类型不存在") : Result.success(cc);
    }

    @PostMapping
    public Result<String> add(@RequestBody CourseCategory category) {
        categoryService.add(category);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody CourseCategory category) {
        categoryService.update(category);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        categoryService.deleteById(id);
        return Result.success("删除成功");
    }
}


