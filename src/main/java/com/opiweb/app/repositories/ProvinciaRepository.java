package com.opiweb.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opiweb.app.domain.Provincia;

public interface ProvinciaRepository extends JpaRepository<Provincia, Long> {
    Provincia findByNombre(String name);
  
}


