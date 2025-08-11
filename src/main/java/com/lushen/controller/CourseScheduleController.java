package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.CourseSchedule;
import com.lushen.pojo.vo.CourseScheduleListVo;
import com.lushen.service.CourseScheduleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/course-schedule")
public class CourseScheduleController {
    
    @Autowired
    private CourseScheduleService courseScheduleService;
    
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        CourseSchedule courseSchedule = courseScheduleService.getById(id);
        if (courseSchedule == null) {
            return Result.error("课程安排不存在");
        }
        return Result.success(courseSchedule);
    }
    
    @GetMapping("/course/{courseId}")
    public Result getByCourseId(@PathVariable Integer courseId) {
        List<CourseSchedule> courseSchedules = courseScheduleService.getByCourseId(courseId);
        return Result.success(courseSchedules);
    }
    
    @GetMapping("/coach/{coachId}")
    public Result getByCoachId(@PathVariable Integer coachId) {
        List<CourseSchedule> courseSchedules = courseScheduleService.getByCoachId(coachId);
        return Result.success(courseSchedules);
    }
    
    @GetMapping("/list")
    public Result getAll() {
        log.info("开始处理课程安排列表请求");
        try {
            List<CourseScheduleListVo> courseSchedules = courseScheduleService.getAllWithDetails();
            log.info("课程安排列表查询结果: 共{}条记录", courseSchedules.size());
            
            if (courseSchedules != null && !courseSchedules.isEmpty()) {
                for (CourseScheduleListVo schedule : courseSchedules) {
                    log.info("课程安排: id={}, courseName={}, coachName={}, scheduleTime={}", 
                        schedule.getId(), schedule.getCourseName(), schedule.getCoachName(), schedule.getScheduleTime());
                }
            }
            
            log.info("准备返回结果");
            Result result = Result.success(courseSchedules);
            log.info("结果创建成功，开始序列化返回");
            return result;
        } catch (Exception e) {
            log.error("获取课程安排列表失败", e);
            log.error("异常类型: {}", e.getClass().getName());
            log.error("异常消息: {}", e.getMessage());
            return Result.error("获取课程安排列表失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/simple")
    public Result getAllSimple() {
        List<CourseSchedule> courseSchedules = courseScheduleService.getAll();
        log.info("简单课程安排列表: 共{}条记录", courseSchedules.size());
        return Result.success(courseSchedules);
    }
    

    
    @GetMapping("/status/{status}")
    public Result getByStatus(@PathVariable String status) {
        List<CourseSchedule> courseSchedules = courseScheduleService.getByStatus(status);
        return Result.success(courseSchedules);
    }
    
    @GetMapping("/date/{scheduledDate}")
    public Result getByScheduledDate(@PathVariable String scheduledDate) {
        LocalDate date = LocalDate.parse(scheduledDate);
        List<CourseSchedule> courseSchedules = courseScheduleService.getByScheduledDate(date);
        return Result.success(courseSchedules);
    }
    
    @PostMapping("/add")
    public Result add(@RequestBody CourseSchedule courseSchedule) {
        try {
            courseScheduleService.add(courseSchedule);
            return Result.success("课程安排添加成功");
        } catch (Exception e) {
            log.error("添加课程安排失败", e);
            return Result.error("添加课程安排失败: " + e.getMessage());
        }
    }
    
    @PutMapping("/update")
    public Result update(@RequestBody CourseSchedule courseSchedule) {
        try {
            courseScheduleService.update(courseSchedule);
            return Result.success("课程安排更新成功");
        } catch (Exception e) {
            log.error("更新课程安排失败", e);
            return Result.error("更新课程安排失败: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        try {
            courseScheduleService.deleteById(id);
            return Result.success("课程安排删除成功");
        } catch (Exception e) {
            log.error("删除课程安排失败", e);
            return Result.error("删除课程安排失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/{id}/increase-participants")
    public Result increaseParticipants(@PathVariable Integer id) {
        try {
            courseScheduleService.increaseParticipants(id);
            return Result.success("参与人数增加成功");
        } catch (Exception e) {
            log.error("增加参与人数失败", e);
            return Result.error("增加参与人数失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/{id}/decrease-participants")
    public Result decreaseParticipants(@PathVariable Integer id) {
        try {
            courseScheduleService.decreaseParticipants(id);
            return Result.success("参与人数减少成功");
        } catch (Exception e) {
            log.error("减少参与人数失败", e);
            return Result.error("减少参与人数失败: " + e.getMessage());
        }
    }
} 