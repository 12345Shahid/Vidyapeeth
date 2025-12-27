package com.vidyapeeth.api.repo;

import com.vidyapeeth.api.entity.Milap;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Bondhon extends JpaRepository<Milap, Long> {
    // 'Bondhon' means bond/connection, representing the enrollment repository
}
