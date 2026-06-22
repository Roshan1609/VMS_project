package com.vms.repository;

import com.vms.dto.PolicyOfficerJPQLStatRespDto;
import com.vms.model.Claim;
import com.vms.model.Officer;
import com.vms.model.Policy;
import com.vms.model.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OfficerRepository extends JpaRepository<Officer,Integer> {

    Officer findByUserUsername(String officeuserrname);


    @Query("""
            select p.officer.name as Officer_Name, count(p.id) as Number_of_Policies
                         from Policy p
                        group by p.id

            """)
    List<PolicyOfficerJPQLStatRespDto> policyByOfficerStat();


    @Query("""
            select p from Policy p
            """)
    List<Policy> getAllPolicies();

    @Query("""
           select p from Proposal p
           where p.status=com.vms.enums.ProposalStatus.APPROVED
           """)
    List<Proposal> getApprovedPolicies();

    @Query("""
            select p from Proposal p
            where p.status=com.vms.enums.ProposalStatus.PENDING
            """)
    List<Proposal> getPendingPolicies();
}
