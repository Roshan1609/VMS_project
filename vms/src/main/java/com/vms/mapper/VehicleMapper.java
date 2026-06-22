package com.vms.mapper;

import com.vms.dto.CustomerVehicleDto;
import com.vms.dto.VechileReqDto;
import com.vms.dto.VehicleInsuranceDto;
import com.vms.model.Policy;
import com.vms.model.Vehicle;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class VehicleMapper {
    public static  CustomerVehicleDto mapEntityToDto(Vehicle vehicle)
    {
        return new CustomerVehicleDto(
                vehicle.getId(),
                vehicle.getVehicleNumber(),
                vehicle.getModel(),
                vehicle.getVehicleType(),
                vehicle.getCustomer().getName()
        );
    }

    public static VehicleInsuranceDto mapEntityToDtoBYvNumber(Policy policy) {
        return new VehicleInsuranceDto(
                policy.getVehicle().getModel(),
                policy.getVehicle().getVehicleColor(),
                policy.getVehicle().getVehicleNumber(),
                policy.getVehicle().getVehicleType(),
                policy.getPackageName()
        );
    }

    public static Vehicle mapDtoToEntity(@Valid VechileReqDto dto) {
        Vehicle vehicle=new Vehicle();
        vehicle.setModel(dto.model());
        vehicle.setVehicleColor(dto.vehicleColor());
        vehicle.setVehicleNumber(dto.vehicleNumber());
        vehicle.setVehicleType(dto.vehicleType());
        return vehicle;
    }
}
