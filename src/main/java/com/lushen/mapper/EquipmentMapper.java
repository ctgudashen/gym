package com.lushen.mapper;

import com.lushen.pojo.entity.Equipment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

@Mapper
public interface EquipmentMapper {
    
    @Select("SELECT * FROM equipment WHERE id = #{id}")
    Equipment getById(Integer id);
    
    @Select("SELECT * FROM equipment WHERE equipment_no = #{equipmentNo}")
    Equipment getByEquipmentNo(String equipmentNo);
    
    @Select("SELECT * FROM equipment")
    List<Equipment> getAll();
    
    @Select("SELECT * FROM equipment WHERE category_id = #{categoryId}")
    List<Equipment> getByCategoryId(Integer categoryId);
    
    @Select("SELECT * FROM equipment WHERE status = #{status}")
    List<Equipment> getByStatus(String status);
    
    @Select("SELECT * FROM equipment WHERE location = #{location}")
    List<Equipment> getByLocation(String location);
    
    @Insert("INSERT INTO equipment(equipment_no, equipment_name, category_id, brand, model, purchase_date, purchase_price, location, status) VALUES(#{equipmentNo}, #{equipmentName}, #{categoryId}, #{brand}, #{model}, #{purchaseDate}, #{purchasePrice}, #{location}, #{status})")
    int insert(Equipment equipment);
    
    @Update("UPDATE equipment SET equipment_name = #{equipmentName}, category_id = #{categoryId}, brand = #{brand}, model = #{model}, purchase_date = #{purchaseDate}, purchase_price = #{purchasePrice}, location = #{location}, status = #{status} WHERE id = #{id}")
    int update(Equipment equipment);
    
    @Delete("DELETE FROM equipment WHERE id = #{id}")
    int deleteById(Integer id);

    // 连表返回分类名称与对齐前端字段
    @Select("SELECT e.id, e.equipment_no AS equipmentNo, e.equipment_name AS name, e.category_id AS categoryId, c.category_name AS categoryName, e.brand, e.model, e.location, e.status, DATE_FORMAT(e.purchase_date, '%Y-%m-%d') AS purchaseDate, NULL AS lastMaintenanceDate FROM equipment e LEFT JOIN equipment_categories c ON e.category_id = c.id")
    java.util.List<com.lushen.pojo.vo.EquipmentListVo> getAllWithCategory();
} 