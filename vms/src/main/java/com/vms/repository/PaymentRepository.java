package com.vms.repository;

import com.vms.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment,Integer> {
    @Query("""
            select p from Payment p
                        where p.policy.id=?1
            """)
    List<Payment> getPaymentBypolicy(int policyId);
}
