package com.prueba_senasoft.crud_senasoft.Repositories;

import com.prueba_senasoft.crud_senasoft.Entities.laboratories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface laboratoriesRepository extends JpaRepository<laboratories, Long> {
}
