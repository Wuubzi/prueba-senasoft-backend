package com.prueba_senasoft.crud_senasoft.Services;

import com.prueba_senasoft.crud_senasoft.Entities.Users;
import com.prueba_senasoft.crud_senasoft.Entities.laboratories;
import com.prueba_senasoft.crud_senasoft.Entities.tests;
import com.prueba_senasoft.crud_senasoft.Repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CrudServices {

    private final values_repository values_repository;
    private final laboratoriesRepository laboratoriesRepository;
    private final UserRepository userRepository;
    private final testRepository testRepository;
    private final doctorsRepository doctorsRepository;

    @Autowired
    public CrudServices(values_repository values_repository,
                        laboratoriesRepository laboratoriesRepository,
                        UserRepository userRepository,
                        testRepository testRepository,
                        doctorsRepository doctorsRepository) {
        this.values_repository = values_repository;
        this.laboratoriesRepository = laboratoriesRepository;
        this.userRepository = userRepository;
        this.doctorsRepository = doctorsRepository;
        this.testRepository = testRepository;
    }

    @Cacheable
    public List<laboratories> getLaboratories(){
     return laboratoriesRepository.findAll();
    }


    public laboratories getLaboratorie(Long id){
        Optional<laboratories> laboratorie = laboratoriesRepository.findById(id);
        if(laboratorie.isEmpty()){
            throw new RuntimeException("Laboratory not found");
        }
        return laboratorie.get();
    }

    @Cacheable
    public List<tests> getTests(){
      return testRepository.findAll();
    }

    public tests getTest(){
     Optional<tests> test = testRepository.findById(1L);
     if(test.isEmpty()){
         throw new RuntimeException("Test not found");
     }
     return test.get();
    }


    public List<tests> getTestsByOrderNumber(String orderNumber) {
        if (orderNumber == null || orderNumber.isBlank()) {
            throw new IllegalArgumentException("El número de orden es obligatorio");
        }
        return testRepository.findByOrderNumber(orderNumber);
    }


    public List<tests> getTestsByDateRange(LocalDateTime startInclusive, LocalDateTime endInclusive) {
        if (startInclusive == null || endInclusive == null) {
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligatorias");
        }
        if (endInclusive.isBefore(startInclusive)) {
            throw new IllegalArgumentException("La fecha fin no puede ser anterior a la fecha inicio");
        }
        return testRepository.findByFechaBetween(startInclusive, endInclusive);
    }
}


