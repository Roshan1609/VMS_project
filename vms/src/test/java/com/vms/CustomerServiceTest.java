package com.vms;

import com.vms.dto.CustomerPolicyDto;
import com.vms.enums.PackageName;
import com.vms.enums.PaymentStatus;
import com.vms.enums.PolicyStatus;
import com.vms.repository.CustomerRepository;
import com.vms.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;


    private CustomerPolicyDto policy1;

    @BeforeEach
    void sampleData() {

        policy1 = new CustomerPolicyDto(
                1,
                PolicyStatus.APPROVED,
                PackageName.BASIC,
                5000.0,
                Instant.now(),
                Instant.now(),
                "TN01AB1234",
                PaymentStatus.APPROVED
        );



    }

    @Test
    void getAllDetails_mustReturnPolicies() {

        when(customerRepository.getAllDetails("john")).thenReturn(List.of(policy1));

        List<CustomerPolicyDto> actualPolicies = customerService.getAllDetails("john");
        assertThat(actualPolicies).hasSize(1);
        verify(customerRepository, times(1)).getAllDetails("john");
    }

    @Test
    void getAllDetails_mustReturnEmptyList() {

        when(customerRepository.getAllDetails("john")).thenReturn(List.of());

        List<CustomerPolicyDto> actualPolicies = customerService.getAllDetails("john");
        assertThat(actualPolicies).isEmpty();
        verify(customerRepository, times(1)).getAllDetails("john");

    }



}
