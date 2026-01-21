package com.example.webdevelopmentapipradipta.controllers;

import com.example.webdevelopmentapipradipta.dtos.request.OrderRequest;
import com.example.webdevelopmentapipradipta.dtos.response.BaseResponseDTO;
import com.example.webdevelopmentapipradipta.dtos.response.PageResponseDTO;
import com.example.webdevelopmentapipradipta.entities.Order;
import com.example.webdevelopmentapipradipta.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<BaseResponseDTO<Order>> create(
            @RequestBody OrderRequest request) {
        BaseResponseDTO<Order> response = orderService.create(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDTO<Order>> update(
            @PathVariable Long id,
            @RequestBody OrderRequest request) {
        return ResponseEntity.ok(orderService.update(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDTO<Order>> getDetail(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getDetail(id));
    }

    @GetMapping
    public ResponseEntity<BaseResponseDTO<PageResponseDTO<Order>>> list(Pageable pageable) {
        return ResponseEntity.ok(orderService.list(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDTO<String>> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancel(id));
    }
}
