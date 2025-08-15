package com.prueba_senasoft.users.Controllers;


import com.prueba_senasoft.users.DTO.Response.ProfileResponseDTO;

import com.prueba_senasoft.users.Services.ProfileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("api/v1/profile")
public class ProfileController {

    private final ProfileService profileService;


    @Autowired
    public ProfileController(ProfileService profileService){
        this.profileService = profileService;
    }


    @GetMapping("/get-profile")
    public ResponseEntity<ProfileResponseDTO> getProfile(@RequestParam Long id_user){
        return new ResponseEntity<>(this.profileService.getProfile(id_user), HttpStatus.OK);
    }


}
