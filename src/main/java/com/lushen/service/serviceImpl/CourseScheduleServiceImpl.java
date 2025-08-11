package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.CourseScheduleMapper;
import com.lushen.pojo.entity.CourseSchedule;
import com.lushen.pojo.vo.CourseScheduleListVo;
import com.lushen.service.CourseScheduleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
public class CourseScheduleServiceImpl implements CourseScheduleService {
    
    @Autowired
    private CourseScheduleMapper courseScheduleMapper;
    
    @Override
    public CourseSchedule getById(Integer id) {
        return courseScheduleMapper.getById(id);
    }
    
    @Override
    public List<CourseSchedule> getByCourseId(Integer courseId) {
        return courseScheduleMapper.getByCourseId(courseId);
    }
    
    @Override
    public List<CourseSchedule> getByCoachId(Integer coachId) {
        return courseScheduleMapper.getByCoachId(coachId);
    }
    
    @Override
    public List<CourseSchedule> getAll() {
        return courseScheduleMapper.getAll();
    }
    
    @Override
    public List<CourseScheduleListVo> getAllWithDetails() {
        log.info("Service: 开始查询课程安排详情列表");
        try {
            List<CourseScheduleListVo> result = courseScheduleMapper.getAllWithDetails();
            log.info("Service: 查询成功，共{}条记录", result != null ? result.size() : 0);
            return result;
        } catch (Exception e) {
            log.error("Service: 查询课程安排详情失败", e);
            throw e;
        }
    }
    
    @Override
    public List<CourseSchedule> getByStatus(String status) {
        return courseScheduleMapper.getByStatus(status);
    }
    
    @Override
    public List<CourseSchedule> getByScheduledDate(LocalDate scheduledDate) {
        return courseScheduleMapper.getByScheduledDate(scheduledDate);
    }
    
    @Override
    public void add(CourseSchedule courseSchedule) {
        // 检查时间冲突
        if (isScheduleConflict(courseSchedule.getCoachId(), courseSchedule.getScheduledDate(), 
                courseSchedule.getStartTime(), courseSchedule.getEndTime())) {
            throw new BaseException("教练在该时间段已有其他课程安排");
        }
        
        // 设置默认值
        if (courseSchedule.getCurrentParticipants() == null) {
            courseSchedule.setCurrentParticipants(0);
        }
        if (courseSchedule.getStatus() == null) {
            courseSchedule.setStatus("SCHEDULED");
        }
        if (courseSchedule.getRoomName() == null || courseSchedule.getRoomName().trim().isEmpty()) {
            courseSchedule.setRoomName("默认教室");
        }
        
        courseScheduleMapper.insert(courseSchedule);
    }
    
    @Override
    public void update(CourseSchedule courseSchedule) {
        CourseSchedule existingSchedule = courseScheduleMapper.getById(courseSchedule.getId());
        if (existingSchedule == null) {
            throw new BaseException("课程安排不存在");
        }
        
        // 检查时间冲突（排除自己）
        if (isScheduleConflict(courseSchedule.getCoachId(), courseSchedule.getScheduledDate(), 
                courseSchedule.getStartTime(), courseSchedule.getEndTime())) {
            // 检查是否是同一个安排
            List<CourseSchedule> conflicts = courseScheduleMapper.getByCoachId(courseSchedule.getCoachId());
            boolean hasConflict = conflicts.stream()
                    .anyMatch(schedule -> !schedule.getId().equals(courseSchedule.getId()) &&
                            schedule.getScheduledDate().equals(courseSchedule.getScheduledDate()) &&
                            schedule.getStartTime().equals(courseSchedule.getStartTime()) &&
                            schedule.getEndTime().equals(courseSchedule.getEndTime()));
            
            if (hasConflict) {
                throw new BaseException("教练在该时间段已有其他课程安排");
            }
        }
        
        courseScheduleMapper.update(courseSchedule);
    }
    
    @Override
    public void deleteById(Integer id) {
        CourseSchedule courseSchedule = courseScheduleMapper.getById(id);
        if (courseSchedule == null) {
            throw new BaseException("课程安排不存在");
        }
        courseScheduleMapper.deleteById(id);
    }
    
    @Override
    public boolean isScheduleConflict(Integer coachId, LocalDate scheduleDate, String startTime, String endTime) {
        List<CourseSchedule> schedules = courseScheduleMapper.getByCoachId(coachId);
        return schedules.stream()
                .anyMatch(schedule -> schedule.getScheduledDate().equals(scheduleDate) &&
                        schedule.getStartTime().equals(startTime) &&
                        schedule.getEndTime().equals(endTime));
    }
    
    @Override
    public void increaseParticipants(Integer id) {
        CourseSchedule courseSchedule = courseScheduleMapper.getById(id);
        if (courseSchedule == null) {
            throw new BaseException("课程安排不存在");
        }
        
        if (courseSchedule.getCurrentParticipants() >= courseSchedule.getMaxParticipants()) {
            throw new BaseException("课程已满员");
        }
        
        courseSchedule.setCurrentParticipants(courseSchedule.getCurrentParticipants() + 1);
        courseScheduleMapper.update(courseSchedule);
    }
    
    @Override
    public void decreaseParticipants(Integer id) {
        CourseSchedule courseSchedule = courseScheduleMapper.getById(id);
        if (courseSchedule == null) {
            throw new BaseException("课程安排不存在");
        }
        
        if (courseSchedule.getCurrentParticipants() <= 0) {
            throw new BaseException("参与人数不能为负数");
        }
        
        courseSchedule.setCurrentParticipants(courseSchedule.getCurrentParticipants() - 1);
        courseScheduleMapper.update(courseSchedule);
    }
} 