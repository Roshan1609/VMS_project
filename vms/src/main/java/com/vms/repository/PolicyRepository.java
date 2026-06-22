package com.vms.repository;

import com.vms.dto.PolicyByOfficerIdDto;
import com.vms.dto.PolicyDto;
import com.vms.enums.PolicyStatus;
import com.vms.model.Policy;
import com.vms.model.Proposal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PolicyRepository extends JpaRepository<Policy,Integer> {

    List<Policy> findByPolicyStatus(PolicyStatus policyStatus);

    List<Policy> findByOfficerUserUsername(String officeuserrname);


    @Query("""
           select new com.vms.dto.PolicyByOfficerIdDto(
                      p.id,
                      p.policyStatus,
                      p.packageName,
                      p.officer.user.createdAt,
                      p.officer.id,
                      p.officer.name
                      )
           from Policy p join p.officer o where o.id=?1
           """)
    List<PolicyByOfficerIdDto> getPolicyByOfficerId(int officerId);

    long countByCustomerId(int customerId);

    long countByCustomerIdAndPolicyStatus(int customerId, PolicyStatus policyStatus);

    @Query("""
            select p from Policy p 
                        join p.customer c 
                                    where c.user.username=?1
            """)
    List<PolicyDto> getByUsername(String username);



}
