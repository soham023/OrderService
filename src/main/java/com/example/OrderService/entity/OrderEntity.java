package com.example.OrderService.entity;

import com.example.OrderService.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="orders")
public class OrderEntity extends BaseEntity{

    private Long userId;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

//    parent entity save does not child will be saved we need to do cascade.all
//    cascade -> cascading effect
//    CascadeType.ALL
//    CascadeType.REMOVE -> if you remove something from order table then corresponding order items will also be removed
//    CascadeType.PERSIST -> if you add something to the order table , then order items will also be persisted
//    CascadeType.
    @OneToMany(mappedBy = "orderEntity", cascade = CascadeType.ALL)
    private List<OrderItemEntity> items;

}
