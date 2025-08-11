package com.lushen.mapper;

import com.lushen.pojo.entity.CourseBooking;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;
import com.lushen.pojo.vo.CourseBookingListVo;

import java.util.List;

@Mapper
public interface CourseBookingMapper {
    
    @Select("SELECT * FROM course_bookings WHERE id = #{id}")
    CourseBooking getById(Integer id);
    
    @Select("SELECT * FROM course_bookings WHERE member_id = #{memberId}")
    List<CourseBooking> getByMemberId(Integer memberId);
    
    @Select("SELECT * FROM course_bookings WHERE schedule_id = #{scheduleId}")
    List<CourseBooking> getByScheduleId(Integer scheduleId);
    
    @Select("SELECT * FROM course_bookings")
    List<CourseBooking> getAll();
    
    @Select("SELECT * FROM course_bookings WHERE attendance_status = #{status}")
    List<CourseBooking> getByStatus(String status);
    
    @Select("SELECT " +
            "b.id, u_member.real_name AS memberName, c.course_name AS courseName, " +
            "u_coach.real_name AS coachName, b.booking_time AS bookingTime, b.attendance_status AS attendanceStatus, " +
            "CONCAT(s.scheduled_date, ' ', s.start_time, '-', s.end_time) AS scheduleTime " +
            "FROM course_bookings b " +
            "LEFT JOIN members m ON b.member_id = m.id " +
            "LEFT JOIN users u_member ON m.user_id = u_member.id " +
            "LEFT JOIN course_schedules s ON b.schedule_id = s.id " +
            "LEFT JOIN courses c ON s.course_id = c.id " +
            "LEFT JOIN coaches co ON s.coach_id = co.id " +
            "LEFT JOIN users u_coach ON co.user_id = u_coach.id " +
            "ORDER BY b.booking_time DESC")
    List<CourseBookingListVo> getAllWithDetails();

    @Insert("INSERT INTO course_bookings(member_id, schedule_id, booking_time, attendance_status) VALUES(#{memberId}, #{scheduleId}, #{bookingTime}, #{attendanceStatus})")
    int insert(CourseBooking courseBooking);
    
    @Update("UPDATE course_bookings SET attendance_status = #{attendanceStatus} WHERE id = #{id}")
    int update(CourseBooking courseBooking);
    
    @Delete("DELETE FROM course_bookings WHERE id = #{id}")
    int deleteById(Integer id);
} 