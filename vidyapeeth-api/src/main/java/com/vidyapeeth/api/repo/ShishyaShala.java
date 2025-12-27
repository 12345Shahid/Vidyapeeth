package com.vidyapeeth.api.repo;

import com.vidyapeeth.api.entity.Shishya;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShishyaShala extends JpaRepository<Shishya, Long> {
    // 'Shala' means place/school, so ShishyaShala is the student repository
}
