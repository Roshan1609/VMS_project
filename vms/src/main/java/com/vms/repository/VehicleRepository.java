package com.vms.repository;

import com.vms.dto.VehicleInsuranceDto;
import com.vms.model.Policy;
import com.vms.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle,Integer> {
    List<Vehicle> findByCustomerName(String customername);

    long countByCustomerId(int customerId);


    @Query("""
            select p from Policy p
            join p.vehicle v
            where p.vehicle.vehicleNumber=?1
            """)
    List<Policy> getVechileBynumber(String vehicleNumber);

    List<Vehicle> findByCustomerUserUsername(String customerusername);
}
