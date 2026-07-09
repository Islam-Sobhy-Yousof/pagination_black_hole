package com.aladly.toy.service;

import com.aladly.toy.dto.OrderItemResponse;
import com.aladly.toy.dto.OrderResponse;
import com.aladly.toy.entity.Order;
import com.aladly.toy.entity.OrderStatus;
import com.aladly.toy.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Page<OrderResponse> getOrdersByStatus(OrderStatus status, Pageable pageable) {
        return orderRepository.findByStatusWithItems(status, pageable)
                .map(this::toResponse);
    }

    public OrderResponse createOrder() {
        Order order = Order.builder()
                .status(OrderStatus.IN_PROGRESS)
                .build();
        return toResponse(orderRepository.save(order));
    }

    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(item -> OrderItemResponse.builder()
                        .id(item.getId())
                        .productName(item.getProductName())
                        .quantity(item.getQuantity())
                        .price(item.getPrice())
                        .build())
                .toList();

        return OrderResponse.builder()
                .id(order.getId())
                .status(order.getStatus())
                .items(items)
                .build();
    }
}