package com.prueba_senasoft.crud_senasoft.Entities;

import jakarta.persistence.*;

@Table(name = "referent_values")
public class referent_values {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_value;

    @Column(name = "value")
    private float value;

    @Column(name = "id_test")
    private int id_test;
}
