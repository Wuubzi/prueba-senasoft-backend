package com.prueba_senasoft.crud_senasoft.Entities;

import jakarta.persistence.*;

@Table(name = "tests")
public class tests {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_test;

    @Column(name = "name_test")
    private String name_test;
    @Column(name = "resultado")
    private float resultado;
    @Column(name = "unidad")
    private int unidad;
    @Column(name = "group_name")
    private String group_name;
    @Column(name = "procedure_name")
    private String procedure_name;


}
