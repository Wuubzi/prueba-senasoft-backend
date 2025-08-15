package com.prueba_senasoft.crud_senasoft.Repositories;

import com.prueba_senasoft.crud_senasoft.Entities.referent_values;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface values_repository extends JpaRepository<referent_values, Long> {
}
