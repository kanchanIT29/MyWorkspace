package com.myzone.work.service;

import com.myzone.work.domain.OrderDTO;
import com.myzone.work.entity.Order;
import com.myzone.work.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Mono<OrderDTO> createOrder(OrderDTO orderDTO) {
        Order order = Order.builder()
                .orderNumber(orderDTO.getOrderNumber())
                .customerId(orderDTO.getCustomerId())
                .status("PENDING")
                .totalAmount(orderDTO.getTotalAmount())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return orderRepository.save(order)
                .map(this::toDTO);
    }

    public Mono<OrderDTO> getOrderById(Long id) {
        return orderRepository.findById(id)
                .map(this::toDTO);
    }

    public Mono<OrderDTO> getOrderByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .map(this::toDTO);
    }

    public Flux<OrderDTO> getOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId)
                .map(this::toDTO);
    }

    public Flux<OrderDTO> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status)
                .map(this::toDTO);
    }

    public Flux<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .map(this::toDTO);
    }

    public Mono<OrderDTO> updateOrder(Long id, OrderDTO orderDTO) {
        return orderRepository.findById(id)
                .flatMap(existingOrder -> {
                    existingOrder.setStatus(orderDTO.getStatus());
                    existingOrder.setTotalAmount(orderDTO.getTotalAmount());
                    existingOrder.setUpdatedAt(LocalDateTime.now());
                    return orderRepository.save(existingOrder);
                })
                .map(this::toDTO);
    }

    public Mono<Void> deleteOrder(Long id) {
        return orderRepository.deleteById(id);
    }

    private OrderDTO toDTO(Order order) {
        return OrderDTO.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .customerId(order.getCustomerId())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }

}
