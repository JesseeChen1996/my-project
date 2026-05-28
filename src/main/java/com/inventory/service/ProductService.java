package com.inventory.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.inventory.dto.ProductCreateDTO;
import com.inventory.dto.ProductQueryDTO;
import com.inventory.dto.ProductUpdateDTO;
import com.inventory.entity.Product;

import java.util.Map;

public interface ProductService extends IService<Product> {

    IPage<Product> queryPage(ProductQueryDTO query);

    Product createProduct(ProductCreateDTO dto);

    Product updateProduct(Long id, ProductUpdateDTO dto);

    void deleteProduct(Long id);

    Map<String, Object> getStats();
}
