package com.vms.service;

import com.vms.dto.CustomerVehicleDto;
import com.vms.dto.VechileReqDto;
import com.vms.dto.VehicleInsuranceDto;
import com.vms.mapper.VehicleMapper;
import com.vms.model.Customer;
import com.vms.model.Policy;
import com.vms.model.Vehicle;
import com.vms.repository.VehicleRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
@Service
@AllArgsConstructor
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final CustomerService customerService;

    public List<CustomerVehicleDto> getVehicleByCustomername(String customername) {
        List<Vehicle> list=vehicleRepository.findByCustomerName(customername);
        return list.stream()
                .map(VehicleMapper::mapEntityToDto)
                .toList();
    }

    public List<VehicleInsuranceDto> getVehicleInsurance(String vehicleNumber) {
        List<Policy> list=vehicleRepository.getVechileBynumber(vehicleNumber);

        return list.stream()
                .map(VehicleMapper::mapEntityToDtoBYvNumber)
                .toList();
    }

    public void add(@Valid VechileReqDto dto, String username) {

        Vehicle vehicle=VehicleMapper.mapDtoToEntity(dto);

        Customer customer=customerService.getByUsername(username);
        vehicle.setCustomer(customer);
        vehicleRepository.save(vehicle);


    }

    public List<Vehicle> getAll(String customerusername) {
        List<Vehicle> vehicles=vehicleRepository.findByCustomerUserUsername(customerusername);

        return vehicles;



    }
}
