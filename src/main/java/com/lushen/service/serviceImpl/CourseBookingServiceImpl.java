package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.CourseBookingMapper;
import com.lushen.pojo.entity.CourseBooking;
import com.lushen.pojo.vo.CourseBookingListVo;
import com.lushen.service.CourseBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CourseBookingServiceImpl implements CourseBookingService {
    
    @Autowired
    private CourseBookingMapper courseBookingMapper;
    
    @Override
    public CourseBooking getById(Integer id) {
        return courseBookingMapper.getById(id);
    }
    
    @Override
    public List<CourseBooking> getByMemberId(Integer memberId) {
        return courseBookingMapper.getByMemberId(memberId);
    }
    
    @Override
    public List<CourseBooking> getByScheduleId(Integer scheduleId) {
        return courseBookingMapper.getByScheduleId(scheduleId);
    }
    
    @Override
    public List<CourseBooking> getAll() {
        return courseBookingMapper.getAll();
    }
    
    @Override
    public List<CourseBooking> getByStatus(String status) {
        return courseBookingMapper.getByStatus(status);
    }

    @Override
    public List<CourseBookingListVo> getAllWithDetails() {
        return courseBookingMapper.getAllWithDetails();
    }
    
    @Override
    public void add(CourseBooking courseBooking) {
        // 设置默认值
        if (courseBooking.getBookingTime() == null) {
            courseBooking.setBookingTime(LocalDate.now());
        }
        if (courseBooking.getAttendanceStatus() == null) {
            courseBooking.setAttendanceStatus("PENDING");
        }
        
        courseBookingMapper.insert(courseBooking);
    }
    
    @Override
    public void update(CourseBooking courseBooking) {
        CourseBooking existingBooking = courseBookingMapper.getById(courseBooking.getId());
        if (existingBooking == null) {
            throw new BaseException("预约记录不存在");
        }
        courseBookingMapper.update(courseBooking);
    }
    
    @Override
    public void deleteById(Integer id) {
        CourseBooking courseBooking = courseBookingMapper.getById(id);
        if (courseBooking == null) {
            throw new BaseException("预约记录不存在");
        }
        courseBookingMapper.deleteById(id);
    }
    
    @Override
    public void cancelBooking(Integer id) {
        CourseBooking courseBooking = courseBookingMapper.getById(id);
        if (courseBooking == null) {
            throw new BaseException("预约记录不存在");
        }
        
        if ("CANCELLED".equals(courseBooking.getAttendanceStatus())) {
            throw new BaseException("预约已取消");
        }
        
        courseBooking.setAttendanceStatus("CANCELLED");
        courseBookingMapper.update(courseBooking);
    }
    
    @Override
    public void confirmBooking(Integer id) {
        CourseBooking courseBooking = courseBookingMapper.getById(id);
        if (courseBooking == null) {
            throw new BaseException("预约记录不存在");
        }
        
        if ("CONFIRMED".equals(courseBooking.getAttendanceStatus())) {
            throw new BaseException("预约已确认");
        }
        
        courseBooking.setAttendanceStatus("CONFIRMED");
        courseBookingMapper.update(courseBooking);
    }
} 