package com.example.shop.payloads;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MenuItemDTO {

    private Long id;

    private String name;

    private BigDecimal price;

    private BigDecimal originalPrice;

    private Integer discountPercent;

    private Boolean combo;

    private Boolean preOrderSale;

    private String description;

    private Long categoryId;

    private List<ImageDTO> images;
}