package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.CourseBooking;
import com.lushen.service.CourseBookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/course-booking")
public class CourseBookingController {
    
    @Autowired
    private CourseBookingService courseBookingService;

    /**
     * 通过课程id预约课程
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        CourseBooking courseBooking = courseBookingService.getById(id);
        if (courseBooking == null) {
            return Result.error("预约记录不存在");
        }
        return Result.success(courseBooking);
    }
    
    @GetMapping("/member/{memberId}")
    public Result getByMemberId(@PathVariable Integer memberId) {
        List<CourseBooking> courseBookings = courseBookingService.getByMemberId(memberId);
        return Result.success(courseBookings);
    }
    
    @GetMapping("/schedule/{scheduleId}")
    public Result getByScheduleId(@PathVariable Integer scheduleId) {
        List<CourseBooking> courseBookings = courseBookingService.getByScheduleId(scheduleId);
        return Result.success(courseBookings);
    }
    
    @GetMapping("/list")
    public Result getAll() {
        List<com.lushen.pojo.vo.CourseBookingListVo> courseBookings = courseBookingService.getAllWithDetails();
        return Result.success(courseBookings);
    }
    
    @GetMapping("/status/{status}")
    public Result getByStatus(@PathVariable String status) {
        List<CourseBooking> courseBookings = courseBookingService.getByStatus(status);
        return Result.success(courseBookings);
    }
    
    @PostMapping("/add")
    public Result add(@RequestBody CourseBooking courseBooking) {
        try {
            courseBookingService.add(courseBooking);
            return Result.success("课程预约添加成功");
        } catch (Exception e) {
            log.error("添加课程预约失败", e);
            return Result.error("添加课程预约失败: " + e.getMessage());
        }
    }
    
    @PutMapping("/update")
    public Result update(@RequestBody CourseBooking courseBooking) {
        try {
            courseBookingService.update(courseBooking);
            return Result.success("课程预约更新成功");
        } catch (Exception e) {
            log.error("更新课程预约失败", e);
            return Result.error("更新课程预约失败: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        try {
            courseBookingService.deleteById(id);
            return Result.success("课程预约删除成功");
        } catch (Exception e) {
            log.error("删除课程预约失败", e);
            return Result.error("删除课程预约失败: " + e.getMessage());
        }
    }
    
    @PutMapping("/{id}/cancel")
    public Result cancelBooking(@PathVariable Integer id) {
        try {
            courseBookingService.cancelBooking(id);
            return Result.success("预约取消成功");
        } catch (Exception e) {
            log.error("取消预约失败", e);
            return Result.error("取消预约失败: " + e.getMessage());
        }
    }
    
    @PutMapping("/{id}/confirm")
    public Result confirmBooking(@PathVariable Integer id) {
        try {
            courseBookingService.confirmBooking(id);
            return Result.success("预约确认成功");
        } catch (Exception e) {
            log.error("确认预约失败", e);
            return Result.error("确认预约失败: " + e.getMessage());
        }
    }
} 