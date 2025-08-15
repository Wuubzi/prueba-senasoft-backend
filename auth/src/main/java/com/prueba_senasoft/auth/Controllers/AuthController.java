package com.prueba_senasoft.auth.Controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.prueba_senasoft.auth.DTO.Request.*;
import com.prueba_senasoft.auth.DTO.Response.AuthResponseDTO;
import com.prueba_senasoft.auth.DTO.Response.ResponseDTO;
import com.prueba_senasoft.auth.Services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {


    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO,
                                                 HttpServletRequest request) {
        return new ResponseEntity<>(authService.Login(loginRequestDTO, request), HttpStatus.OK);
    }
}
