package com.myzone.work.repo;

import com.myzone.work.entity.Customer;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface CustomerRepository extends R2dbcRepository<Customer, String> {
    Mono<Customer> findByEmail(String email);
}
