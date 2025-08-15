package com.prueba_senasoft.crud_senasoft.Repositories;

import com.prueba_senasoft.crud_senasoft.Entities.Doctors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface doctorsRepository extends JpaRepository<Doctors, Long> {
}
