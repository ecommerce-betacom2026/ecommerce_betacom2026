package com.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.models.Payment;

public interface IPaymentRepository extends JpaRepository<Payment, Integer>{

}
