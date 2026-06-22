package com.vms.dto;

import com.vms.enums.PackageName;
import com.vms.enums.PolicyStatus;

import java.time.Instant;

public record AdminPolicyDto (
        int id,
        PackageName packageName,
        PolicyStatus policyStatus,
        Instant startDate,
        String Customername,
        String Officername
){
}
