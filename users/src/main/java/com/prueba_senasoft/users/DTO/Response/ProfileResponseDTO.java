package com.prueba_senasoft.users.DTO.Response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class ProfileResponseDTO implements Serializable {
 private String firstName;
 private String lastName;
 private String email;
 private String phoneNumber;
 private String address;
 private LocalDate bornDate;
 private int identificationNumber;
 private String identificationType;
 private String avatar;
}
