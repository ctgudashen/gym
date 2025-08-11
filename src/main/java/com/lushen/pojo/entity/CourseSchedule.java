package com.lushen.pojo.entity;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CourseSchedule {
    private Integer id; // 课程安排ID
    private Integer courseId; // 课程ID
    private Integer coachId; // 教练ID
    private String roomName; // 教室名称
    private LocalDate scheduledDate; // 安排日期
    private String startTime; // 开始时间
    private String endTime; // 结束时间
    private Integer maxParticipants; // 最大参与人数
    private Integer currentParticipants; // 当前参与人数
    private String status; // 状态
    private LocalDate createdAt; // 创建时间
    private LocalDate updatedAt; // 更新时间
}