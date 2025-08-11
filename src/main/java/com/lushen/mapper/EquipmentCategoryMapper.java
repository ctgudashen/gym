package com.lushen.mapper;

import com.lushen.pojo.entity.EquipmentCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EquipmentCategoryMapper {

    EquipmentCategory getById(Integer id);

    List<EquipmentCategory> getPage(
            @Param("categoryName") String categoryName,
            @Param("status") String status,
            @Param("offset") int offset,
            @Param("pageSize") int pageSize
    );

    long countByQuery(
            @Param("categoryName") String categoryName,
            @Param("status") String status
    );

    int insert(EquipmentCategory category);

    int update(EquipmentCategory category);

    int deleteById(Integer id);
}


