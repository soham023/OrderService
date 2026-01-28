package com.example.OrderService.service;

import com.example.OrderService.clients.ProductServiceClient;
import com.example.OrderService.dto.CreateOrderResponseDTO;
import com.example.OrderService.dto.OrderItemRequestDTO;
import com.example.OrderService.dto.OrderRequestDTO;
import com.example.OrderService.dto.ProductDTO;
import com.example.OrderService.entity.OrderEntity;
import com.example.OrderService.entity.OrderItemEntity;
import com.example.OrderService.mapper.OrderItemMapper;
import com.example.OrderService.mapper.OrderMapper;
import com.example.OrderService.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("orderService")
public class OrderService implements IOrderService{

    // it will interact with OrderRepository
    private final OrderRepository orderRepository;
    // it will interact and ProductClient also
    private final ProductServiceClient productServiceClient;

    public OrderService(OrderRepository _orderRepository, ProductServiceClient productServiceClient){
        this.orderRepository = _orderRepository;
        this.productServiceClient = productServiceClient;
    }

    @Override
    public CreateOrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO) {
        //  Persist the order in order table > OrderRequestDTO > OrderEntity
        OrderEntity orderEntity = OrderMapper.toEntity(orderRequestDTO);


        List<OrderItemEntity> items = new ArrayList<>();

        for(OrderItemRequestDTO itemDTO : orderRequestDTO.getItems()){
            // fetch the product details for every items
            ProductDTO product =  productServiceClient.getProductById(itemDTO.getProductId());
            double pricePerUnit = product.getPrice();
            double totalPrice = pricePerUnit * itemDTO.getQuantity();

            OrderItemEntity orderItem = OrderItemMapper.toEntity(
                    itemDTO,
                    orderEntity,
                    pricePerUnit,
                    totalPrice
            );

            items.add(orderItem);
        }
        //
        orderEntity.setItems(items);
        OrderEntity createdOrder = orderRepository.save(orderEntity);
//        orderItemRepository.saveAll()

        return OrderMapper.toCreateOrderResponseDTO(createdOrder);
    }
}
