package com.vidyapeeth.api.repo;

import com.vidyapeeth.api.entity.Pathshala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoiKhata extends JpaRepository<Pathshala, Long> {
    // 'BoiKhata' means books and notebooks, representing the course repository
}
