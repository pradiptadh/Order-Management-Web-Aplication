package com.example.webdevelopmentapipradipta.services;

import com.example.webdevelopmentapipradipta.dtos.request.OrderRequest;
import com.example.webdevelopmentapipradipta.dtos.response.BaseResponseDTO;
import com.example.webdevelopmentapipradipta.dtos.response.PageResponseDTO;
import com.example.webdevelopmentapipradipta.entities.Order;
import com.example.webdevelopmentapipradipta.exceptions.BadRequestException;
import com.example.webdevelopmentapipradipta.exceptions.ResourceNotFoundException;
import com.example.webdevelopmentapipradipta.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static com.example.webdevelopmentapipradipta.constants.OrderConstant.STATUS_SUCCESS;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    public BaseResponseDTO<Order> create(OrderRequest request) {

        if (request.getAmount() == null || request.getAmount().signum() <= 0) {
            throw new BadRequestException("Amount must be greater than zero");
        }

        Order order = Order.builder()
                .customerName(request.getCustomerName())
                .itemName(request.getItemName())
                .amount(request.getAmount())
                .status(Order.OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        orderRepository.save(order);

        return BaseResponseDTO.<Order>builder()
                .status(STATUS_SUCCESS)
                .message("Order successfully created")
                .code(HttpStatus.CREATED.value())
                .data(order)
                .build();
    }

    public BaseResponseDTO<Order> update(Long id, OrderRequest request) {
        Order order = getOrder(id);

        if (order.getStatus() == Order.OrderStatus.CANCELLED) {
            throw new BadRequestException("Cancelled order cannot be updated");
        }

        order.setCustomerName(request.getCustomerName());
        order.setItemName(request.getItemName());
        order.setAmount(request.getAmount());
        order.setStatus(Order.OrderStatus.UPDATED);
        order.setUpdatedAt(LocalDateTime.now());

        orderRepository.save(order);

        return BaseResponseDTO.<Order>builder()
                .status(STATUS_SUCCESS)
                .message("Order successfully updated")
                .code(HttpStatus.OK.value())
                .data(order)
                .build();
    }

    @Transactional(readOnly = true)
    public BaseResponseDTO<Order> getDetail(Long id) {
        Order order = getOrder(id);

        return BaseResponseDTO.<Order>builder()
                .status(STATUS_SUCCESS)
                .message("Order detail retrieved successfully")
                .code(HttpStatus.OK.value())
                .data(order)
                .build();
    }

    @Transactional(readOnly = true)
    public BaseResponseDTO<PageResponseDTO<Order>> list(Pageable pageable) {

        Page<Order> page = orderRepository.findAll(pageable);

        PageResponseDTO<Order> pageResponse = PageResponseDTO.<Order>builder()
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();

        return BaseResponseDTO.<PageResponseDTO<Order>>builder()
                .status(STATUS_SUCCESS)
                .message("Order list retrieved successfully")
                .code(HttpStatus.OK.value())
                .data(pageResponse)
                .build();
    }

    public BaseResponseDTO<String> cancel(Long id) {
        Order order = getOrder(id);

        if (order.getStatus() == Order.OrderStatus.CANCELLED) {
            throw new BadRequestException("Order already cancelled");
        }

        order.setStatus(Order.OrderStatus.CANCELLED);
        order.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(order);

        return BaseResponseDTO.<String>builder()
                .status(STATUS_SUCCESS)
                .message("Order successfully cancelled")
                .code(HttpStatus.OK.value())
                .data("Order cancelled")
                .build();
    }

    @Transactional(readOnly = true)
    protected Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));
    }
}
