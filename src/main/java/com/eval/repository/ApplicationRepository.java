package com.eval.repository;

import com.eval.model.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ApplicationRepository extends JpaRepository<Application,Integer> {
    @Query("""
            select a from Application a
                                    where a.jobSeeker.user.username=?1
            """)
    Page<Application> getByUsername( String username,Pageable pageable);
}
