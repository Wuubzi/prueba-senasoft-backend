package com.prueba_senasoft.users.Repositories;

import com.prueba_senasoft.users.Entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByIdentification_number(int identification_number);

}
