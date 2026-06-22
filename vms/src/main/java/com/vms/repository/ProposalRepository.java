package com.vms.repository;

import com.vms.model.Proposal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProposalRepository extends JpaRepository<Proposal,Integer> {
    @Query("""
            select p from Proposal p
                        join p.vehicle
                        join p.policy
                        where p.customer.user.username=:customerUsername
            """)
    List<Proposal> getAllByCustomer(@Param("customerUsername")String customerUsername);

    @Query("""
            select p from Proposal p
                        join p.vehicle
                        join p.policy
                        where p.status="PENDING"
            """)
    Page<Proposal> getByStatus(Pageable pageable);

    @Query("""
            select p from Proposal p
                        join p.policy po
                        join p.vehicle v
                        join p.customer c
                        where p.customer.user.username=:username
            """)
    List<Proposal> getActivePolicy(String username);

    @Query("""
            select p from Proposal p
            where p.isActive=?1
            """)
    Page<Proposal> getAllActive(boolean b, Pageable pageable);

    @Query("""
            select p from Proposal p
                        join p.vehicle
                        join p.policy
                        where p.status="APPROVED"
            """)
    Page<Proposal> getApproved(Pageable pageable);
}
