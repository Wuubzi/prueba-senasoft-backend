package com.prueba_senasoft.crud_senasoft.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_user;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "last_name")
    private String last_name;
    @Column(name = "email", unique = true)
    private String email;
    @Column(name = "phone_number")
    private String phoneNumber;
    @Column(name = "address")
    private String address;
    @Column
    private LocalDateTime born_date;
    @Column
    private int identification_number;
    @Column
    private String type_identification;
    @Column
    private String biologic_sex;
    @Column(nullable = false)
    private String avatar = "https://i.pinimg.com/736x/5a/29/9e/5a299e4d3df7af991eae3bd9504bb63e.jpg";
    @Column(updatable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

}
