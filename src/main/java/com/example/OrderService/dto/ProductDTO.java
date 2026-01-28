package com.example.OrderService.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private String image;
    private Double price;
    private String description;
    private Long id;
    private String title;
    private Long categoryId;
}
