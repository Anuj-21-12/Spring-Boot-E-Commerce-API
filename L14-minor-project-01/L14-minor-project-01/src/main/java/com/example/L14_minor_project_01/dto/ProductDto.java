package com.example.L14_minor_project_01.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {

        private Long id;
        private String name;
        private String description;

        private Double price;
}
