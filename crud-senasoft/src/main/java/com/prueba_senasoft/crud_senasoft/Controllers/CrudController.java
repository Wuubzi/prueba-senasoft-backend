package com.prueba_senasoft.crud_senasoft.Controllers;

import com.prueba_senasoft.crud_senasoft.Entities.laboratories;
import com.prueba_senasoft.crud_senasoft.Entities.tests;
import com.prueba_senasoft.crud_senasoft.Services.CrudServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/crud-senasoft")
public class CrudController {

    private final CrudServices crudServices;

    @Autowired
    public CrudController(CrudServices crudServices){
        this.crudServices = crudServices;
    }

    @GetMapping("get-laboratories")
    public ResponseEntity<List<laboratories>> getLaboratories(){
        return new ResponseEntity<>(crudServices.getLaboratories(), HttpStatus.OK);
    }

    @GetMapping("get-laboratories")
    public ResponseEntity<laboratories> getLaboratorie(){
        return new ResponseEntity<>(crudServices.getLaboratorie(1L), HttpStatus.OK);
    }

    @GetMapping("get-tests")
    public ResponseEntity<List<tests>> getTests(){
        return new ResponseEntity<>(crudServices.getTests(), HttpStatus.OK);
    }

    @GetMapping("get-test")
    public ResponseEntity<tests>  getTest(){
        return new ResponseEntity<>(crudServices.getTest(), HttpStatus.OK);
    }

    @GetMapping("get-order-number")
    public List<tests> getByOrderNumber(@RequestParam String orderNumber) {
        return crudServices.getTestsByOrderNumber(orderNumber);
    }


    @GetMapping("get-date-range")
    public List<tests> getByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return crudServices.getTestsByDateRange(start, end);
    }



}
