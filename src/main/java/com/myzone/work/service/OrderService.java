package com.myzone.work.service;

import com.myzone.work.domain.OrderDTO;
import com.myzone.work.entity.Order;
import com.myzone.work.repo.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Mono<OrderDTO> createOrder(OrderDTO orderDTO) {
        Order order = new Order(
                null,
                orderDTO.getOrderNumber(),
                orderDTO.getCustomerId(),
                "PENDING",
                orderDTO.getTotalAmount(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );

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
        System.out.println("Fetching all orders from the database");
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
        return new OrderDTO(
                order.getId(),
                order.getOrderNumber(),
                order.getCustomerId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }

}

