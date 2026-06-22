package com.vms;

import com.vms.dto.VechileReqDto;
import com.vms.enums.VechileType;
import com.vms.model.Customer;
import com.vms.model.Vehicle;
import com.vms.repository.CustomerRepository;
import com.vms.repository.VehicleRepository;
import com.vms.service.CustomerService;
import com.vms.service.VehicleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;
    @Mock
    private CustomerService customerService;

    @InjectMocks
    private VehicleService vehicleService;

    private VechileReqDto dto;
    private Customer customer;
    private Vehicle vehicle1;
    private Vehicle vehicle2;

    @BeforeEach
    public void SampleData(){
        customer = new Customer();
        customer.setId(1);
        dto = new VechileReqDto("Honda City", "White", "TN01AB1234", VechileType.CAR);
        vehicle1 = new Vehicle();
        vehicle2 = new Vehicle();
    }
    @Test
    void addVehicle_mustSaveVehicle() {
        when(customerService.getByUsername("john")).thenReturn(customer);

        vehicleService.add(dto, "john");
        verify(customerService, times(1)).getByUsername("john");
        verify(vehicleRepository, times(1)).save(any(Vehicle.class));
    }
    @Test
    void getAllVehicles_mustReturnVehicles() {
        when(vehicleRepository.findByCustomerUserUsername("john")).thenReturn(List.of(vehicle1, vehicle2));

        List<Vehicle> result = vehicleService.getAll("john");
        assertThat(result).hasSize(2);
        verify(vehicleRepository, times(1)).findByCustomerUserUsername("john");
    }

    @Test
    void getAllVehicles_mustReturnEmptyList() {

        when(vehicleRepository.findByCustomerUserUsername("john")).thenReturn(List.of());
        List<Vehicle> result = vehicleService.getAll("john");
        assertThat(result).isEmpty();
    }

}
