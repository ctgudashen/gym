package com.lushen.pojo.vo;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CourseScheduleListVo {
    private Integer id; // 课程安排ID
    private Integer courseId; // 课程ID
    private String courseName; // 课程名称
    private Integer coachId; // 教练ID
    private String coachName; // 教练名称
    private String roomName; // 教室名称
    private LocalDate scheduledDate; // 安排日期
    private String startTime; // 开始时间
    private String endTime; // 结束时间
    private String scheduleTime; // 上课时间（前端显示用，格式化后的时间）
    private Integer duration; // 课程时长（前端显示用，分钟数）
    private Integer maxParticipants; // 最大参与人数
    private Integer currentParticipants; // 当前参与人数
    private String status; // 状态
    private LocalDateTime createdAt; // 创建时间
    private LocalDateTime updatedAt; // 更新时间
}
