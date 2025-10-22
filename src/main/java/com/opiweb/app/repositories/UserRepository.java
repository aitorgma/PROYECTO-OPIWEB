package com.opiweb.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opiweb.app.domain.Usuario;

public interface UserRepository extends JpaRepository<Usuario, Long> {
    Usuario findByUsername(String username);
    boolean existsByUsername(String username);
}
