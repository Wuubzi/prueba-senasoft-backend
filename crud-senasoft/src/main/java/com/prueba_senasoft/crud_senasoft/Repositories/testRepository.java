package com.prueba_senasoft.crud_senasoft.Repositories;

import com.prueba_senasoft.crud_senasoft.Entities.tests;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface testRepository extends JpaRepository<tests, Long> {
    List<tests> findByOrderNumber(String orderNumber);

    List<tests> findByFechaBetween(LocalDateTime startInclusive, LocalDateTime endInclusive);
}
