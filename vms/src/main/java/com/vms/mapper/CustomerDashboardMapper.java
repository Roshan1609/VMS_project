package com.vms.mapper;

import com.vms.dto.CustomerDashboardDto;
import com.vms.model.Customer;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CustomerDashboardMapper {

    public CustomerDashboardDto maptoDto(Customer customer, long totalvehicle, long totalpolicy, long activepolicy, long pendingpolicy) {
    return new CustomerDashboardDto(
            customer.getName(),
            customer.getAddress(),
            totalvehicle,
            totalpolicy,
            activepolicy,
            pendingpolicy
    );
    }
}
