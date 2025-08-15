package com.prueba_senasoft.auth.Services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.prueba_senasoft.auth.DTO.Request.*;
import com.prueba_senasoft.auth.DTO.Response.AuthResponseDTO;
import com.prueba_senasoft.auth.DTO.Response.ResponseDTO;
import com.prueba_senasoft.auth.Entities.Users;
import com.prueba_senasoft.auth.Exceptions.*;
import com.prueba_senasoft.auth.RabbitMQ.Producer;
import com.prueba_senasoft.auth.Repositories.UserRepository;
import com.prueba_senasoft.auth.Utils.CodeGenerator;
import com.prueba_senasoft.auth.Utils.DateFormat;
import com.prueba_senasoft.auth.Utils.JwtToken;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class AuthService {

    private final DateFormat dateFormat;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtToken jwtToken;

    @Autowired
    public AuthService(DateFormat dateFormat,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtToken jwtToken,
                       Producer producer,
                       CodeGenerator codeGenerator,
                       ValueOperations<String, String> valueOperations){
        this.dateFormat = dateFormat;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtToken = jwtToken;
    }



    public AuthResponseDTO Login(LoginRequestDTO loginRequestDTO, HttpServletRequest request) {
        Optional<Users> userOptional = userRepository.findUsersByIdentification_number(loginRequestDTO.getIdentification_number());

        if(!userOptional.isEmpty()) {
            throw new UserNotExistException();
        }

        Users user = userOptional.get();

        String token = jwtToken.generateToken(user.getId_user(), user.getEmail());
        return getAuthResponseDTO("P-200", "Login successful! Welcome back.", token, request);
    }

    private ResponseDTO getResponseDTO(String code, String message, String identifier, HttpServletRequest request){
        ResponseDTO response = new ResponseDTO();
        response.setCode(code);
        response.setMessage(message);
        response.setIdentifier(identifier);
        response.setUri(request.getRequestURI());
        response.setTimestamp(dateFormat.getDate());
        return response;
    }
    private AuthResponseDTO getAuthResponseDTO(String code, String message, String token, HttpServletRequest request){
        AuthResponseDTO authResponseDTO = new AuthResponseDTO();
        authResponseDTO.setCode(code);
        authResponseDTO.setUri(request.getRequestURI());
        authResponseDTO.setTimestamp(dateFormat.getDate());
        authResponseDTO.setToken(token);
        authResponseDTO.setMessage(message);
        return authResponseDTO;
    }
}
