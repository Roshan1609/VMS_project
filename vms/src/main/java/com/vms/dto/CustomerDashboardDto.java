package com.vms.dto;

public record CustomerDashboardDto(
         String customerName,
         String address,
         long totalVehicles,
         long totalPolicies,
         long activePolicies,
         long pendingPolicies
) {
}
