package org.example.patterns.controller;

import org.example.patterns.dto.OrderRequestDto;
import org.example.patterns.dto.OrderResponseDto;
import org.example.patterns.dto.OrderShortDto;
import org.example.patterns.patterns.facade.OrderFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderFacade orderFacade;

    public OrderController(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderRequestDto requestDto) {
        OrderResponseDto response = orderFacade.createOrder(requestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<OrderShortDto>> getAllOrders() {
        return ResponseEntity.ok(orderFacade.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderShortDto> getOrderById(@PathVariable Long id) {
        OrderShortDto dto = orderFacade.getOrderById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }
}
