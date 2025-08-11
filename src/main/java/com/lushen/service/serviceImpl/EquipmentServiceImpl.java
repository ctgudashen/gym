package com.lushen.service.serviceImpl;

import com.lushen.common.exception.BaseException;
import com.lushen.mapper.EquipmentMapper;
import com.lushen.pojo.entity.Equipment;
import com.lushen.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@Service
public class EquipmentServiceImpl implements EquipmentService {
    
    @Autowired
    private EquipmentMapper equipmentMapper;
    
    @Override
    public Equipment getById(Integer id) {
        return equipmentMapper.getById(id);
    }
    
    @Override
    public Equipment getByEquipmentNo(String equipmentNo) {
        return equipmentMapper.getByEquipmentNo(equipmentNo);
    }
    
    @Override
    public List<Equipment> getAll() {
        return equipmentMapper.getAll();
    }

    @Override
    public java.util.List<com.lushen.pojo.vo.EquipmentListVo> getAllWithCategory() {
        return equipmentMapper.getAllWithCategory();
    }
    
    @Override
    public List<Equipment> getByCategoryId(Integer categoryId) {
        return equipmentMapper.getByCategoryId(categoryId);
    }
    
    @Override
    public List<Equipment> getByStatus(String status) {
        return equipmentMapper.getByStatus(status);
    }
    
    @Override
    public List<Equipment> getByLocation(String location) {
        return equipmentMapper.getByLocation(location);
    }
    
    @Override
    public void add(Equipment equipment) {
        // 生成器材编号
        if (equipment.getEquipmentNo() == null || equipment.getEquipmentNo().isEmpty()) {
            equipment.setEquipmentNo(generateEquipmentNo());
        }
        
        // 设置默认值
        if (equipment.getStatus() == null) {
            equipment.setStatus("AVAILABLE");
        }
        if (equipment.getPurchaseDate() == null) {
            equipment.setPurchaseDate(LocalDate.now());
        }
        
        equipmentMapper.insert(equipment);
    }
    
    @Override
    public void update(Equipment equipment) {
        Equipment existingEquipment = equipmentMapper.getById(equipment.getId());
        if (existingEquipment == null) {
            throw new BaseException("器材不存在");
        }
        equipmentMapper.update(equipment);
    }
    
    @Override
    public void deleteById(Integer id) {
        Equipment equipment = equipmentMapper.getById(id);
        if (equipment == null) {
            throw new BaseException("器材不存在");
        }
        equipmentMapper.deleteById(id);
    }
    
    @Override
    public String generateEquipmentNo() {
        String datePrefix = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomSuffix = String.format("%04d", new Random().nextInt(10000));
        String equipmentNo = "E" + datePrefix + randomSuffix;
        
        // 确保编号唯一
        while (isEquipmentNoExists(equipmentNo)) {
            randomSuffix = String.format("%04d", new Random().nextInt(10000));
            equipmentNo = "E" + datePrefix + randomSuffix;
        }
        
        return equipmentNo;
    }
    
    @Override
    public boolean isEquipmentNoExists(String equipmentNo) {
        return equipmentMapper.getByEquipmentNo(equipmentNo) != null;
    }
} 