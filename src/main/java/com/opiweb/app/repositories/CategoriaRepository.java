package com.opiweb.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opiweb.app.domain.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    Categoria findByNombre(String name);
  
}


