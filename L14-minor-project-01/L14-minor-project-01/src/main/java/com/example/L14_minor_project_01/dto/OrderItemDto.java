package com.example.L14_minor_project_01.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemDto {

    private Long productId;
    private String productName;
    private String productDescription;
    private Integer quantity;
    private Double unitPrice;
    private Double totalPrice;

}
