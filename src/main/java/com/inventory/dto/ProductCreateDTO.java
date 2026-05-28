package com.inventory.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "创建产品请求")
public class ProductCreateDTO {

    @NotBlank(message = "产品名称不能为空")
    @Schema(description = "产品名称", example = "iPhone 15")
    private String name;

    @Schema(description = "分类", example = "手机")
    private String category;

    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.01", message = "价格必须大于0")
    @Schema(description = "价格", example = "6999.00")
    private BigDecimal price;

    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能为负数")
    @Schema(description = "库存数量", example = "100")
    private Integer stock;

    @Schema(description = "描述", example = "Apple iPhone 15 128GB")
    private String description;
}
