package com.example.OrderService.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "orderItems")
public class OrderItemEntity extends BaseEntity{

    private Long productId;

    private int quantity;

    private double pricePerUnitAttheOrderedTime;

    private double totalPrice;

    @ManyToOne
    @JoinColumn(name = "orderId", nullable = false)
    private OrderEntity orderEntity;

}
