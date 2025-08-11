package com.lushen.service;

import com.lushen.pojo.entity.CourseSchedule;
import com.lushen.pojo.vo.CourseScheduleListVo;
import java.time.LocalDate;
import java.util.List;

public interface CourseScheduleService {
    
    CourseSchedule getById(Integer id);
    
    List<CourseSchedule> getByCourseId(Integer courseId);
    
    List<CourseSchedule> getByCoachId(Integer coachId);
    
    List<CourseSchedule> getAll();
    
    List<CourseScheduleListVo> getAllWithDetails();
    
    List<CourseSchedule> getByStatus(String status);
    
    List<CourseSchedule> getByScheduledDate(LocalDate scheduledDate);
    
    void add(CourseSchedule courseSchedule);
    
    void update(CourseSchedule courseSchedule);
    
    void deleteById(Integer id);
    
    // 检查课程安排是否冲突
    boolean isScheduleConflict(Integer coachId, LocalDate scheduleDate, String startTime, String endTime);
    
    // 增加参与人数
    void increaseParticipants(Integer id);
    
    // 减少参与人数
    void decreaseParticipants(Integer id);
} 