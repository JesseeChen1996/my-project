package com.inventory.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Product query parameters")
public class ProductQueryDTO {

    @Schema(description = "Product name (fuzzy match)", example = "iPhone")
    private String name;

    @Schema(description = "Category", example = "手机")
    private String category;

    @Schema(description = "Page number, starting from 1", example = "1")
    private Integer pageNum = 1;

    @Schema(description = "Page size", example = "10")
    private Integer pageSize = 10;
}
