package com.vms.repository;

import com.vms.model.Addon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddonRepository extends JpaRepository<Addon,Integer> {
}
