package com.example.OrderService.mapper;


import com.example.OrderService.dto.CreateOrderResponseDTO;
import com.example.OrderService.dto.OrderRequestDTO;
import com.example.OrderService.entity.OrderEntity;
import com.example.OrderService.enums.OrderStatus;

public class OrderMapper {
    public static OrderEntity toEntity(OrderRequestDTO orderRequestDTO){

        return OrderEntity.builder()
                .userId(orderRequestDTO.getUserId())
                .orderStatus(OrderStatus.PENDING)
                .build();
    }

    public static CreateOrderResponseDTO toCreateOrderResponseDTO(OrderEntity createdOrder) {
        return CreateOrderResponseDTO.builder()
                .orderId(createdOrder.getId())
                .status(createdOrder.getOrderStatus())
                .build();
    }
}
