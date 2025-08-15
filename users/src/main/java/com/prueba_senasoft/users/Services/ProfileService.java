package com.prueba_senasoft.users.Services;


import com.prueba_senasoft.users.DTO.Response.ResponseDTO;
import com.prueba_senasoft.users.Repositories.UsersRepository;
import com.prueba_senasoft.users.DTO.Response.ProfileResponseDTO;
import com.prueba_senasoft.users.Entities.Users;
import com.prueba_senasoft.users.Utils.DateFormat;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class ProfileService {

    private final UsersRepository usersRepository;
    private final DateFormat dateFormat;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public ProfileService(UsersRepository usersRepository,
                        DateFormat dateFormat,
                        PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.dateFormat = dateFormat;
        this.passwordEncoder = passwordEncoder;
    }



    @Cacheable(value = "profile", key = "#id_user")
    public ProfileResponseDTO getProfile(Long id_user) {
        Optional<Users> userOptional = usersRepository.findById(id_user);
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("User not found");
        }

        ProfileResponseDTO profileResponseDTO = new ProfileResponseDTO();
        profileResponseDTO.setEmail(userOptional.get().getEmail());
        profileResponseDTO.setAvatar(userOptional.get().getAvatar());
        profileResponseDTO.setFirstName(userOptional.get().getName());
        profileResponseDTO.setLastName(userOptional.get().getLast_name());
        profileResponseDTO.setBornDate(LocalDate.from(userOptional.get().getBorn_date()));
        profileResponseDTO.setIdentificationNumber(userOptional.get().getIdentification_number());
        profileResponseDTO.setIdentificationType(userOptional.get().getType_identification());
        profileResponseDTO.setPhoneNumber(userOptional.get().getPhoneNumber());
        profileResponseDTO.setAddress(userOptional.get().getAddress());

        return profileResponseDTO;
    }


    private ResponseDTO getResponseDTO(String code, String message, HttpServletRequest request){
        ResponseDTO response = new ResponseDTO();
        response.setCode(code);
        response.setMessage(message);
        response.setUri(request.getRequestURI());
        response.setTimestamp(dateFormat.getDate());
        return response;
    }

}
