package com.prueba_senasoft.auth.DTO.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.sql.Timestamp;
import java.time.LocalDate;

@Data
public class LoginRequestDTO {
 @NotBlank(message = "Email cannot be empty")
 private String type_identification;
 @NotNull
 private int identification_number;

 @Past(message = "born_date must be in the past")
 @JsonFormat(pattern = "yyyy-MM-dd")
 private LocalDate born_date;

}
