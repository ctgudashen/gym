package com.lushen.service;

import com.lushen.pojo.entity.Coach;
import com.lushen.pojo.vo.CoachListVo;
import java.util.List;

public interface CoachService {
    
    Coach getById(Integer id);
    
    Coach getByUserId(Integer userId);
    
    Coach getByCoachNo(String coachNo);
    
    List<Coach> getAll();
    
    List<CoachListVo> getAllWithUser();
    
    List<Coach> getByStatus(String status);
    
    void add(Coach coach);
    
    void update(Coach coach);
    
    void deleteById(Integer id);
    
    // 生成教练编号
    String generateCoachNo();
    
    // 检查教练编号是否已存在
    boolean isCoachNoExists(String coachNo);
} 