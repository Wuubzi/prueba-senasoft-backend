package com.prueba_senasoft.crud_senasoft.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class laboratories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_order;
    @Column(name = "order_date")
    private LocalDate order_date;
    @Column(name = "document_order")
    private int document_order;
    @Column(name = "group_name")
    private String group_name;
    @Column(name = "procedure_name")
    private int procedure_name;
}
