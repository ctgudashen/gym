package com.lushen.mapper;

import com.lushen.pojo.entity.Coach;
import com.lushen.pojo.vo.CoachListVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CoachMapper {
    
    Coach getById(Integer id);
    
    Coach getByUserId(Integer userId);
    
    Coach getByCoachNo(String coachNo);
    
    List<Coach> getAll();
    
    List<Coach> getByStatus(String status);
    
    int insert(Coach coach);
    
    int update(Coach coach);
    
    int deleteById(Integer id);

    List<CoachListVo> getAllWithUser();
} 