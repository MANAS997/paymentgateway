package com.example.paymentgateway.merchant.repository;

import com.example.paymentgateway.merchant.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByMerchant_IdAndEmail(UUID merchantId, String email);
}

