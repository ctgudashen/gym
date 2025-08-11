package com.lushen.service;

import com.lushen.pojo.entity.CourseBooking;
import com.lushen.pojo.vo.CourseBookingListVo;

import java.util.List;

public interface CourseBookingService {
    
    CourseBooking getById(Integer id);
    
    List<CourseBooking> getByMemberId(Integer memberId);
    
    List<CourseBooking> getByScheduleId(Integer scheduleId);
    
    List<CourseBooking> getAll();
    
    List<CourseBooking> getByStatus(String status);

    List<CourseBookingListVo> getAllWithDetails();
    
    void add(CourseBooking courseBooking);
    
    void update(CourseBooking courseBooking);
    
    void deleteById(Integer id);
    
    // 取消预约
    void cancelBooking(Integer id);
    
    // 确认预约
    void confirmBooking(Integer id);
} 