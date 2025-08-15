package com.example.L14_minor_project_01.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderDetailDto {

    private Long orderId;
    private List<OrderItemDto> orderItemList;

    private Double orderTotalPrice;
}
