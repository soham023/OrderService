package com.example.OrderService.mapper;

import com.example.OrderService.dto.OrderItemRequestDTO;
import com.example.OrderService.entity.OrderEntity;
import com.example.OrderService.entity.OrderItemEntity;

public class OrderItemMapper {
    public static OrderItemEntity toEntity( OrderItemRequestDTO itemDTO,
                                           OrderEntity orderEntity,
                                           double pricePerUnit,
                                           double totalPrice){

        return OrderItemEntity.builder()
                .productId(itemDTO.getProductId())
                .quantity(itemDTO.getQuantity())
                .pricePerUnitAttheOrderedTime(pricePerUnit)
                .totalPrice(totalPrice)
                .orderEntity(orderEntity)
                .build();
    }
}
