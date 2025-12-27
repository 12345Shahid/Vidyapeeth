package com.vidyapeeth.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Milap { // The Enrollment
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_shomporko; // 'shomporko' means relation in Bengali

    @ManyToOne
    private Shishya chela; // 'chela' means disciple/student in Hindi

    @ManyToOne
    private Pathshala boi; // 'boi' means book, representing the course
}
