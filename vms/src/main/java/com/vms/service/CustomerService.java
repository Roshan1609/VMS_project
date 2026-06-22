package com.vms.service;

import com.vms.dto.CoimbinedStatDto;
import com.vms.dto.CustomerDashboardDto;
import com.vms.dto.CustomerPolicyDto;
import com.vms.dto.CustomerSignupDto;
import com.vms.enums.PolicyStatus;
import com.vms.enums.Role;
import com.vms.exception.ResourceNotFoundException;
import com.vms.mapper.CustomerDashboardMapper;
import com.vms.model.*;
import com.vms.repository.ClaimRepository;
import com.vms.repository.CustomerRepository;
import com.vms.repository.PolicyRepository;
import com.vms.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final VehicleRepository vehicleRepository;
    private final PolicyRepository policyRepository;
    private final CustomerDashboardMapper customerDashboardMapper;
    private final ClaimRepository claimRepository;

    @Value("${customer.password.temp}")
    private String CustomerTemppassword;

    public List<CustomerPolicyDto> getAllDetails(String username)
    {
        List<CustomerPolicyDto> policy=customerRepository.getAllDetails(username);
        return policy;
    }

    public void Csignup(CustomerSignupDto dto)
    {
        String username=dto.username();
        String phone=dto.phone();
        String address=dto.address();
        String dob= dto.dob();

        String password=CustomerTemppassword;

        String encodedpassword=passwordEncoder.encode(password);
        Role role= Role.CUSTOMER;
        User user=new User();
        user.setUsername(username);
        user.setPassword(encodedpassword);
        user.setRole(role);

        Customer customer=new Customer();
        customer.setName(username);
        customer.setUser(user);
        customer.setPhone(phone);
        customer.setAddress(address);
        customer.setDob(dob);

        customerRepository.save(customer);
    }

    public CustomerDashboardDto getDashboard(int customerId) {
        Customer customer=customerRepository.findById(customerId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Customer ID....."));

        long totalvehicle=vehicleRepository.countByCustomerId(customerId);
        long totalpolicy=policyRepository.countByCustomerId(customerId);
        long activepolicy=policyRepository.countByCustomerIdAndPolicyStatus(customerId, PolicyStatus.APPROVED);
        long pendingpolicy=policyRepository.countByCustomerIdAndPolicyStatus(customerId,PolicyStatus.PENDING);

        return customerDashboardMapper.maptoDto(customer,totalvehicle,totalpolicy,activepolicy,pendingpolicy);
    }

    public Customer getByID(int customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(()->new ResourceNotFoundException("Invalid Customer ID...."));
    }

    public Customer getByUsername(String username) {

        return customerRepository.findByUserUsername(username);
    }

    public Customer getByCustomername(String customerusername) {
        return customerRepository.findByUserUsername(customerusername);
    }

    public CoimbinedStatDto getAllCustomerStat(String customerusername) {
        List<Proposal> activePolicy=customerRepository.getActivePolicy(customerusername);
        List<Proposal> pendingPolicy=customerRepository.getPendingPolicy(customerusername);
        List<Vehicle> vehicles=vehicleRepository.findByCustomerUserUsername(customerusername);
        List<Claim> claims=claimRepository.findByPolicyCustomerUserUsername(customerusername);
        List<String> labels=List.of("Active Policy","Pending Policy","Vehicles","Claims");
        List<Long> counts=List.of((long)activePolicy.size(),(long)pendingPolicy.size(),(long)vehicles.size(),(long)claims.size());
        return new CoimbinedStatDto(
                labels,counts
        );
    }

}
