package com.inventory.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.inventory.dto.ProductCreateDTO;
import com.inventory.dto.ProductQueryDTO;
import com.inventory.dto.ProductUpdateDTO;
import com.inventory.entity.Product;
import com.inventory.mapper.ProductMapper;
import com.inventory.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Override
    public IPage<Product> queryPage(ProductQueryDTO query) {
        Page<Product> page = new Page<>(query.getPageNum(), query.getPageSize());
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(query.getName())) {
            wrapper.like(Product::getName, query.getName());
        }
        if (StringUtils.hasText(query.getCategory())) {
            wrapper.eq(Product::getCategory, query.getCategory());
        }
        wrapper.orderByDesc(Product::getCreateTime);

        return this.page(page, wrapper);
    }

    @Override
    public Product createProduct(ProductCreateDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setDescription(dto.getDescription());
        this.save(product);
        return product;
    }

    @Override
    public Product updateProduct(Long id, ProductUpdateDTO dto) {
        Product product = this.getById(id);
        if (product == null) {
            throw new RuntimeException("Product not found: " + id);
        }

        if (StringUtils.hasText(dto.getName())) {
            product.setName(dto.getName());
        }
        if (dto.getCategory() != null) {
            product.setCategory(dto.getCategory());
        }
        if (dto.getPrice() != null) {
            product.setPrice(dto.getPrice());
        }
        if (dto.getStock() != null) {
            product.setStock(dto.getStock());
        }
        if (dto.getDescription() != null) {
            product.setDescription(dto.getDescription());
        }
        this.updateById(product);
        return product;
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = this.getById(id);
        if (product == null) {
            throw new RuntimeException("Product not found: " + id);
        }
        this.removeById(id);
    }

    @Override
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        long totalCount = this.count();
        stats.put("totalProducts", totalCount);

        List<Product> allProducts = this.list();
        int totalStock = allProducts.stream().mapToInt(Product::getStock).sum();
        stats.put("totalStock", totalStock);

        List<Map<String, Object>> categoryStats = this.baseMapper.selectCategoryStats();
        stats.put("categoryStats", categoryStats);

        return stats;
    }
}
