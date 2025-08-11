package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.Equipment;
import com.lushen.service.EquipmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/equipment")
public class EquipmentController {
    
    @Autowired
    private EquipmentService equipmentService;
    
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Equipment equipment = equipmentService.getById(id);
        if (equipment == null) {
            return Result.error("器材不存在");
        }
        return Result.success(equipment);
    }
    
    @GetMapping("/no/{equipmentNo}")
    public Result getByEquipmentNo(@PathVariable String equipmentNo) {
        Equipment equipment = equipmentService.getByEquipmentNo(equipmentNo);
        if (equipment == null) {
            return Result.error("器材不存在");
        }
        return Result.success(equipment);
    }
    
    @GetMapping("/list")
    public Result<java.util.List<com.lushen.pojo.vo.EquipmentListVo>> getAll() {
        java.util.List<com.lushen.pojo.vo.EquipmentListVo> equipments = equipmentService.getAllWithCategory();
        return Result.success(equipments);
    }
    
    @GetMapping("/category/{categoryId}")
    public Result getByCategoryId(@PathVariable Integer categoryId) {
        List<Equipment> equipments = equipmentService.getByCategoryId(categoryId);
        return Result.success(equipments);
    }
    
    @GetMapping("/status/{status}")
    public Result getByStatus(@PathVariable String status) {
        List<Equipment> equipments = equipmentService.getByStatus(status);
        return Result.success(equipments);
    }
    
    @GetMapping("/location/{location}")
    public Result getByLocation(@PathVariable String location) {
        List<Equipment> equipments = equipmentService.getByLocation(location);
        return Result.success(equipments);
    }
    
    @PostMapping("/add")
    public Result add(@RequestBody Equipment equipment) {
        try {
            equipmentService.add(equipment);
            return Result.success("器材添加成功");
        } catch (Exception e) {
            log.error("添加器材失败", e);
            return Result.error("添加器材失败: " + e.getMessage());
        }
    }
    
    @PutMapping("/update")
    public Result update(@RequestBody Equipment equipment) {
        try {
            equipmentService.update(equipment);
            return Result.success("器材更新成功");
        } catch (Exception e) {
            log.error("更新器材失败", e);
            return Result.error("更新器材失败: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        try {
            equipmentService.deleteById(id);
            return Result.success("器材删除成功");
        } catch (Exception e) {
            log.error("删除器材失败", e);
            return Result.error("删除器材失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/generate-no")
    public Result generateEquipmentNo() {
        String equipmentNo = equipmentService.generateEquipmentNo();
        return Result.success(equipmentNo);
    }
} 