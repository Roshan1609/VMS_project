package com.vms.repository;


import com.vms.model.Claim;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim,Integer> {
    @Query("""
           select c from Claim c
                      join c.proposal p
                                 where p.customer.user.username=?1
           """)

    List<Claim> getClaimByCustomerusername(String username);


    @Query("""
        select c from Claim c
        join c.policy p
        join p.customer ct
        join p.vehicle v
        where c.id=?1
        """)
    List<Claim> getClaimFullDetailsById(int claimId);
    @Query("""
            select c from Claim c
                        join c.proposal p
                                    where c.claim_status="PENDING"
            """)
    Page<Claim> getPendingClaims(Pageable pageable);


    List<Claim> findByPolicyCustomerUserUsername(String customerusername);


    @Query(
            """
            select c from Claim c
            """
    )
    List<Claim> getAllClaims();
}
