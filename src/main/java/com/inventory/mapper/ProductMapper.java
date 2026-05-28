package com.inventory.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.inventory.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    @Select("SELECT category, COUNT(*) as count, SUM(stock) as totalStock FROM product WHERE is_deleted = 0 GROUP BY category")
    List<Map<String, Object>> selectCategoryStats();
}
