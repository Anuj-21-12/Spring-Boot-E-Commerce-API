package com.example.L14_minor_project_01.dto;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;


@Getter
@Setter
public class SearchProductDto implements Serializable {

    private static final long serialVersionUID = 1;
    private List<ProductDto> productDtoList;
    private Long totalRows;
    private Integer totalPages;


}
