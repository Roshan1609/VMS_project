package com.vms.mapper;

import com.vms.dto.PolicRespDto;
import com.vms.dto.PolicyDto;
import com.vms.dto.PolicyOfficerDto;
import com.vms.dto.PolicyRespoDto;
import com.vms.model.Policy;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class PolicyMapper {
    public Policy mapToPolicy(PolicyDto policyDto)
    {
        Policy policy=new Policy();
        policy.setPolicyStatus(policyDto.policyStatus());
        policy.setReviewRemarks(policyDto.reviewRemarks());
        policy.setReviewStatus(policyDto.reviewStatus());
        policy.setPackageName(policyDto.packageName());
        policy.setPremiumAmount(policyDto.premiumAmount());
        return policy;
    }


    public PolicyOfficerDto mapEntitytoDto(Policy policy)
    {
        return new PolicyOfficerDto(
                policy.getId(),
                policy.getPolicyStatus(),
                policy.getPackageName(),
                policy.getStartDate(),
                policy.getOfficer().getId(),
                policy.getOfficer().getName(),
                policy.getOfficer().getUser().getUsername()
        );
    }


    public static PolicRespDto mapToPolicyResp(Policy policy) {
        return new PolicRespDto(
                policy.getCustomer().getName(),
                policy.getPackageName(),
                policy.getPolicyStatus(),
                policy.getPremiumAmount(),
                policy.getReviewRemarks(),
                policy.getReviewStatus()
        );
    }
}
