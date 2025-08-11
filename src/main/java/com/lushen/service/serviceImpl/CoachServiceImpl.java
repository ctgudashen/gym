package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.CoachMapper;
import com.lushen.pojo.entity.Coach;
import com.lushen.pojo.entity.User;
import com.lushen.service.CoachService;
import com.lushen.service.UserService;
import com.lushen.pojo.vo.CoachListVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.apache.ibatis.exceptions.TooManyResultsException;

@Service
public class CoachServiceImpl implements CoachService {

    @Autowired
    private CoachMapper coachMapper;
    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;
    @Autowired
    private UserService userService;

    @Value("${coach.default.hourlyRate}")
    private BigDecimal hourlyRate;

    @Value("${coach.default.Rating}")
    private BigDecimal rating;

    @Value("${coach.default.status}")
    private String status;

    @Override
    public Coach getById(Integer id) {
        return coachMapper.getById(id);
    }

    @Override
    public Coach getByUserId(Integer userId) {
        return coachMapper.getByUserId(userId);
    }

    @Override
    public Coach getByCoachNo(String coachNo) {
        return coachMapper.getByCoachNo(coachNo);
    }

    @Override
    public List<Coach> getAll() {
        return coachMapper.getAll();
    }

    @Override
    public List<CoachListVo> getAllWithUser() {
        return coachMapper.getAllWithUser();
    }

    @Override
    public List<Coach> getByStatus(String status) {
        return coachMapper.getByStatus(status);
    }

    @Override
    public void add(Coach coach) {
        // 若未传 userId，尝试通过姓名/手机号解析用户
        if (coach.getUserId() == null) {
            User resolved = null;
            if (coach.getTransientPhone() != null && !coach.getTransientPhone().isEmpty()) {
                resolved = userService.getByPhone(coach.getTransientPhone());
            }
            if (resolved == null && coach.getTransientRealName() != null && !coach.getTransientRealName().isEmpty()) {
                try {
                    resolved = userService.getByRealName(coach.getTransientRealName());
                } catch (TooManyResultsException e) {
                    throw new BaseException("存在重名用户，请提供手机号以精确匹配");
                }
            }
            if (resolved == null) {
                throw new BaseException("未找到匹配的用户，请先注册实名账号");
            }
            coach.setUserId(resolved.getId());
        }

        // 检查用户是否存在
        if (userService.getById(coach.getUserId()) == null) {
            throw new BaseException("用户不存在，请先创建用户");
        }

        if (coachMapper.getByUserId(coach.getUserId()) != null) {
            throw new BaseException("该用户已经是教练,不能重复添加");
        }

        if (coach.getHourlyRate() != null) {
            if (coach.getHourlyRate().compareTo(BigDecimal.ZERO) < 0) {
                throw new BaseException("课时费不能为负数");
            }
        } else {
            //设置为默认值
            coach.setHourlyRate(hourlyRate);
        }

        if (coach.getCoachNo() != null && coachMapper.getByCoachNo(coach.getCoachNo()) != null) {
            throw new BaseException("当前教练编号重复,请重新输入");
        }

        // 生成教练编号
        if (coach.getCoachNo() == null || coach.getCoachNo().isEmpty()) {
            coach.setCoachNo(generateCoachNo());
        }

        // 设置默认值
        if (coach.getRating() == null) {
            coach.setRating(new java.math.BigDecimal("5.00"));
        }

        if (coach.getStatus() == null) {
            coach.setStatus(status);
        }

        coachMapper.insert(coach);
    }


    @Override
    public void update(Coach coach) {
        Coach existingCoach = coachMapper.getById(coach.getId());
        if (existingCoach == null) {
            throw new BaseException("教练不存在");
        }
        coachMapper.update(coach);
    }

    @Override
    public void deleteById(Integer id) {
        Coach coach = coachMapper.getById(id);
        if (coach == null) {
            throw new BaseException("教练不存在");
        }
        coachMapper.deleteById(id);
    }

    @Override
    public String generateCoachNo() {
        String datePrefix = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE); // yyyyMMdd
        // 原子自增，线程安全；每天 0 点自动归零
        Long seqObj = redisTemplate.opsForValue().increment("coach_no_seq:" + datePrefix);
        long seq = (seqObj != null) ? seqObj : 1L;
        if (seq == 1) {           // 第一次使用时设置当天 24:00 过期
            redisTemplate.expire("coach_no_seq:" + datePrefix, Duration.ofDays(1));
        }
        return "C" + datePrefix + String.format("%04d", seq);
    }

    @Override
    public boolean isCoachNoExists(String coachNo) {
        return coachMapper.getByCoachNo(coachNo) != null;
    }
} 