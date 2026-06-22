package com.vms;

import com.vms.dto.PolicyOfficerDto;
import com.vms.dto.PolicyPackageDto;
import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;
import com.vms.enums.ReviewStatus;
import com.vms.mapper.PolicyMapper;
import com.vms.model.Officer;
import com.vms.model.Policy;
import com.vms.repository.PolicyRepository;
import com.vms.service.OfficerService;
import com.vms.service.PolicyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static java.time.Instant.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PolicyServiceTest {
    @Mock
    private PolicyRepository policyRepository;

    @Mock
    private OfficerService officerService;

    @Mock
    private PolicyMapper policyMapper;

    @InjectMocks
    private PolicyService policyService;

    private Policy policy;
    private Policy updatedPolicy;
    private Policy policy1;
    private Policy policy2;

    private Officer officer;

    private Policy p1;
    private Policy p2;

    @BeforeEach
    void sampleData(){
        policy = new Policy();
        policy.setId(1);
        policy.setPackageName(PackageName.BASIC);
        policy.setPolicyStatus(PolicyStatus.APPROVED);
        policy.setPremiumAmount(5000.0);
        policy.setReviewRemarks("Good");

        updatedPolicy = new Policy();
        updatedPolicy.setPackageName(PackageName.STANDARD);
        updatedPolicy.setPolicyStatus(PolicyStatus.APPROVED);
        updatedPolicy.setPremiumAmount(5000.0);
        updatedPolicy.setReviewRemarks("updated remark");
        updatedPolicy.setReviewStatus(ReviewStatus.APPROVED);

        policy1 = new Policy();
        policy1.setId(1);

        policy2 = new Policy();
        policy2.setId(2);

        officer = new Officer();
        officer.setId(1);

        p1 = new Policy();
        p1.setId(1);
        p1.setPackageName(PackageName.BASIC);
        p1.setPremiumAmount(5000.0);

        p2 = new Policy();
        p2.setId(2);
        p2.setPackageName(PackageName.STANDARD);
        p2.setPremiumAmount(3000.0);
    }
    @Test
    void deletePolicy_mustDeletePolicy() {
        doNothing().when(policyRepository).deleteById(1);
        policyService.delete(1);
        verify(policyRepository, times(1)).deleteById(1);
    }
    @Test
    void updatePolicy_mustUpdateAndSavePolicy() {
        when(policyRepository.findById(1)).thenReturn(Optional.of(policy));
        when(policyRepository.save(any(Policy.class))).thenReturn(policy);

        policyService.update(1, updatedPolicy);
        verify(policyRepository, times(1)).findById(1);
        verify(policyRepository, times(1)).save(any(Policy.class));
    }
    @Test
    void getType_mustReturnPoliciesByStatus() {

        when(policyRepository.findByPolicyStatus(PolicyStatus.APPROVED)).thenReturn(List.of(policy1, policy2));

        List<Policy> result = policyService.getType(PolicyStatus.APPROVED);
        assertThat(result).hasSize(2);
        assertThat(result).contains(policy1, policy2);
        verify(policyRepository, times(1)).findByPolicyStatus(PolicyStatus.APPROVED);
    }
    @Test
    void getPolicyByOfficerName_mustReturnPolicies() {
        PolicyOfficerDto dto1 = new PolicyOfficerDto(1, PolicyStatus.APPROVED, PackageName.BASIC,now(), 1, "officer1", "user1");

        when(officerService.getByOfficername("john")).thenReturn(officer);
        when(policyRepository.findByOfficerUserUsername("john")).thenReturn(List.of(policy1));
        when(policyMapper.mapEntitytoDto(policy1)).thenReturn(dto1);

        List<PolicyOfficerDto> result = policyService.getPolicyByOfficerName("john");
        assertThat(result).hasSize(1);
        verify(officerService).getByOfficername("john");
        verify(policyRepository).findByOfficerUserUsername("john");
        verify(policyMapper).mapEntitytoDto(policy1);
    }
    @Test
    void getPackage_mustReturnPolicyPackages() {

        when(policyRepository.findAll()).thenReturn(List.of(p1, p2));

        List<PolicyPackageDto> result = policyService.getPackage();
        assertThat(result).hasSize(2);
        assertThat(result.get(0).id()).isEqualTo(1);
        assertThat(result.get(0).packageName()).isEqualTo(PackageName.BASIC);
        assertThat(result.get(0).premiumAmount()).isEqualTo(5000.0);

        assertThat(result.get(1).id()).isEqualTo(2);
        assertThat(result.get(1).packageName()).isEqualTo(PackageName.STANDARD);
        assertThat(result.get(1).premiumAmount()).isEqualTo(3000.0);
        verify(policyRepository, times(1)).findAll();
    }
}
