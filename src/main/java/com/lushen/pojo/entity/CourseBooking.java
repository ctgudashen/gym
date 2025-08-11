package com.lushen.pojo.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CourseBooking {
    private Integer id; // 预约ID
    private Integer memberId; // 会员ID
    private Integer scheduleId; // 课程安排ID
    private LocalDate bookingTime; // 预约时间
    private String attendanceStatus; // 出席状态
    private BigDecimal paymentAmount; // 支付金额
    private String paymentStatus; // 支付状态
    private Integer rating; // 课程评分
    private String feedback; // 反馈意见
}