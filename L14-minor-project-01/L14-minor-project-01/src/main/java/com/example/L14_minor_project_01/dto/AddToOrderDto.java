package com.example.L14_minor_project_01.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToOrderDto {

    //private Long orderId;

    private Long productId;

    private Integer quantity;
    private Long userId;
}
