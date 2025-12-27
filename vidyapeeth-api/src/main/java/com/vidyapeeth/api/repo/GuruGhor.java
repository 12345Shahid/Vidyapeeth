package com.vidyapeeth.api.repo;

import com.vidyapeeth.api.entity.Guru;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuruGhor extends JpaRepository<Guru, Long> {
    // 'Ghor' means house, so GuruGhor is the Guru's house/repository
}
