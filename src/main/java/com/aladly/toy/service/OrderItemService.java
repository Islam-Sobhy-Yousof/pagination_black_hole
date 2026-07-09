package com.aladly.toy.service;

import com.aladly.toy.dto.OrderItemRequest;
import com.aladly.toy.dto.OrderItemResponse;
import com.aladly.toy.entity.Order;
import com.aladly.toy.entity.OrderItem;
import com.aladly.toy.repository.OrderItemRepository;
import com.aladly.toy.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;

    public OrderItemResponse addOrderItem(OrderItemRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        OrderItem item = OrderItem.builder()
                .productName(request.getProductName())
                .quantity(request.getQuantity())
                .price(request.getPrice())
                .order(order)
                .build();

        item = orderItemRepository.save(item);

        return OrderItemResponse.builder()
                .id(item.getId())
                .productName(item.getProductName())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .build();
    }
}