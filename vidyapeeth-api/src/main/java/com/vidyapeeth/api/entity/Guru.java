package com.vidyapeeth.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Guru { // The Teacher
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_asol; // 'asol' means real/primary in Bengali

    private String nam_bolobolo; // informal name field
    private String bisoy_expert; // 'bisoy' means subject in Bengali
}
