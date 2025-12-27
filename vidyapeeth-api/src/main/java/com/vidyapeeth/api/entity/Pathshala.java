package com.vidyapeeth.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Pathshala { // The Course
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_ghor; // 'ghor' means room/house in Bengali

    private String shironam_ajob; // 'shironam' means title, 'ajob' means strange
    private String bivoron_lomba; // 'bivoron' means description, 'lomba' means long

    @ManyToOne
    private Guru ustadji; // 'ustadji' means teacher/master in Hindi/Urdu
}
