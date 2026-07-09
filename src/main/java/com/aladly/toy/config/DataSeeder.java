package com.aladly.toy.config;

import com.aladly.toy.entity.Order;
import com.aladly.toy.entity.OrderItem;
import com.aladly.toy.entity.OrderStatus;
import com.aladly.toy.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final OrderRepository orderRepository;

    @Override
    public void run(String... args) {
        if (orderRepository.count() > 0) return;

        Order order1 = Order.builder()
                .status(OrderStatus.IN_PROGRESS)
                .build();
        order1.setItems(List.of(
                OrderItem.builder().productName("Laptop").quantity(1).price(1200.0).order(order1).build(),
                OrderItem.builder().productName("Mouse").quantity(2).price(25.0).order(order1).build()
        ));

        Order order2 = Order.builder()
                .status(OrderStatus.COMPLETED)
                .build();
        order2.setItems(List.of(
                OrderItem.builder().productName("Keyboard").quantity(1).price(80.0).order(order2).build()
        ));

        Order order3 = Order.builder()
                .status(OrderStatus.CANCELED)
                .build();
        order3.setItems(List.of(
                OrderItem.builder().productName("Monitor").quantity(1).price(300.0).order(order3).build(),
                OrderItem.builder().productName("HDMI Cable").quantity(3).price(10.0).order(order3).build()
        ));

        Order order4 = Order.builder()
                .status(OrderStatus.IN_PROGRESS)
                .build();
        order4.setItems(List.of(
                OrderItem.builder().productName("Webcam").quantity(1).price(60.0).order(order4).build()
        ));

        orderRepository.saveAll(List.of(order1, order2, order3, order4));
    }
}