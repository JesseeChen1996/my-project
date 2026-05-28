package com.inventory.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "更新产品请求")
public class ProductUpdateDTO {

    @Schema(description = "产品名称", example = "iPhone 15 Pro")
    private String name;

    @Schema(description = "分类", example = "手机")
    private String category;

    @DecimalMin(value = "0.01", message = "价格必须大于0")
    @Schema(description = "价格", example = "8999.00")
    private BigDecimal price;

    @Min(value = 0, message = "库存不能为负数")
    @Schema(description = "库存数量", example = "200")
    private Integer stock;

    @Schema(description = "描述", example = "Apple iPhone 15 Pro 256GB")
    private String description;
}
