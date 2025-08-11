package com.lushen.mapper;

import com.lushen.pojo.entity.CourseSchedule;
import com.lushen.pojo.vo.CourseScheduleListVo;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface CourseScheduleMapper {
    
    CourseSchedule getById(Integer id);
    
    List<CourseSchedule> getByCourseId(Integer courseId);
    
    List<CourseSchedule> getByCoachId(Integer coachId);
    
    List<CourseSchedule> getAll();
    
    List<CourseScheduleListVo> getAllWithDetails();
    
    List<CourseSchedule> getByStatus(String status);
    
    List<CourseSchedule> getByScheduledDate(LocalDate scheduledDate);
    
    int insert(CourseSchedule courseSchedule);
    
    int update(CourseSchedule courseSchedule);
    
    int deleteById(Integer id);
} 