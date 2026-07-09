package com.aladly.toy.service;

import com.aladly.toy.dto.OrderItemResponse;
import com.aladly.toy.dto.OrderResponse;
import com.aladly.toy.entity.Order;
import com.aladly.toy.entity.OrderStatus;
import com.aladly.toy.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Page<OrderResponse> getOrdersByStatus(OrderStatus status, Pageable pageable) {
        Page<Long> idPage = orderRepository.findIdsByStatus(status, pageable);

        List<Long> ids = idPage.getContent();

        if (ids.isEmpty()) {
            return new PageImpl<>(List.of(), pageable, idPage.getTotalElements());
        }

        List<Order> ordersWithItems = orderRepository.findByIdInWithItems(ids);

        Map<Long, Order> byId = ordersWithItems.stream()
                .collect(Collectors.toMap(Order::getId, o -> o));

        List<OrderResponse> content = ids.stream()
                .map(byId::get)
                .map(this::toResponse)
                .toList();

        return new PageImpl<>(content, pageable, idPage.getTotalElements());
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