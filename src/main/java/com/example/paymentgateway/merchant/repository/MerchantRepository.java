package com.example.paymentgateway.merchant.repository;

import com.example.paymentgateway.common.enums.MerchantStatus;
import com.example.paymentgateway.merchant.entity.AppUser;
import com.example.paymentgateway.merchant.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MerchantRepository extends JpaRepository<Merchant, UUID> {
    boolean existsByEmail(String email);
    List<Merchant> findByStatus(MerchantStatus merchantStatus);

}
