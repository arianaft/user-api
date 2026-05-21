package com.portfolio.userapi.repository;

import com.portfolio.userapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByNombre(String nombre);
    List<User> findByEdad(int edad);
    List<User> findByNombreContainingIgnoreCase(String texto);
    boolean existsByNombre(String nombre);
    boolean existsByEmail(String email);
}
