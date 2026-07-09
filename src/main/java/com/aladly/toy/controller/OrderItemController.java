package com.aladly.toy.controller;

import com.aladly.toy.dto.OrderItemRequest;
import com.aladly.toy.dto.OrderItemResponse;
import com.aladly.toy.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order-items")
@RequiredArgsConstructor
public class OrderItemController {

    private final OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<OrderItemResponse> addOrderItem(@RequestBody OrderItemRequest request) {
        return ResponseEntity.ok(orderItemService.addOrderItem(request));
    }
}