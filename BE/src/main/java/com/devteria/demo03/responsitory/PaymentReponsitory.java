package com.devteria.demo03.responsitory;

import com.devteria.demo03.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentReponsitory extends JpaRepository<Payments, Long> {
    Optional<Payments> findByTxnRef(String txnRef);

}
