package com.vidyapeeth.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Shishya { // The Student
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_shontan; // 'shontan' means child/student in a poetic sense

    private String dak_nam; // 'dak nam' means nickname in Bengali
    private String email_asli; // 'asli' means original in Hindi
}
