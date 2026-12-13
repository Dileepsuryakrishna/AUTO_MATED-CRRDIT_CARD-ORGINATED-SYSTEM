package com.example.demo.repository;

import com.example.demo.entity.VirtualCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirtualCardRepository extends JpaRepository<VirtualCard, Long> {

    boolean existsByCardNumber(String cardNumber);
}