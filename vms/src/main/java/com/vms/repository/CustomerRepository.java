package com.vms.repository;

import com.vms.dto.CustomerPolicyDto;
import com.vms.model.Customer;
import com.vms.model.Policy;
import com.vms.model.Proposal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
    @Query("""
           select new com.vms.dto.CustomerPolicyDto(
                       p.id,
                       p.policyStatus,
                       p.packageName,
                       p.premiumAmount,
                       p.startDate,
                       p.endDate,
                       v.vehicleNumber,
                       py.payment_status
           )
           from Policy p
           join p.vehicle v
           join Payment py on py.policy.id=p.id
           join Claim c on c.policy.id=p.id
           where p.customer.user.username=?1
          """)
    List<CustomerPolicyDto> getAllDetails(String username);

    Customer findByUserUsername(String username);

    @Query("""
            select p from Proposal p
                        join p.customer c
                                    where c.user.username=?1
                                                and p.status=com.vms.enums.ProposalStatus.APPROVED
            """)
    List<Proposal> getActivePolicy(String customerusername);

    @Query("""
            select p from Proposal p
                        join p.customer c
                                    where c.user.username=?1
                                                and p.status=com.vms.enums.ProposalStatus.PENDING
            """)
    List<Proposal> getPendingPolicy(String customerusername);
}
