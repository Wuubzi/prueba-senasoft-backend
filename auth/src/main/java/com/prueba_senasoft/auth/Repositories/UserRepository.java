package com.prueba_senasoft.auth.Repositories;

import com.prueba_senasoft.auth.Entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
    @Query(value = "SELECT * FROM users WHERE identification_number = :indentification_number",nativeQuery = true )
    Optional<Users> findUsersByIdentification_number(@Param("identification_number") int identification_number);
}
