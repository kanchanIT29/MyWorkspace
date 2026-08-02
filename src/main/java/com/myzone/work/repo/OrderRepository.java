package com.myzone.work.repo;

import com.myzone.work.entity.Order;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface OrderRepository extends R2dbcRepository<Order, Long> {

    Mono<Order> findByOrderNumber(String orderNumber);

    Flux<Order> findByCustomerId(String customerId);

    @Query("SELECT * FROM orders WHERE status = :status")
    Flux<Order> findByStatus(String status);

}
