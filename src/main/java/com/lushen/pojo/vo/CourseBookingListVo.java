package com.lushen.pojo.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CourseBookingListVo {
    private Integer id;
    private String memberName;
    private String courseName;
    private String coachName;
    private LocalDateTime bookingTime;
    private String attendanceStatus;
    private String scheduleTime;
}
