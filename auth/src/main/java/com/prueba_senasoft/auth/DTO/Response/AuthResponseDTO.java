package com.prueba_senasoft.auth.DTO.Response;

import lombok.Data;

@Data
public class AuthResponseDTO {
    private String timestamp;
    private String code;
    private String message;
    private String token;
    private String uri;
}
