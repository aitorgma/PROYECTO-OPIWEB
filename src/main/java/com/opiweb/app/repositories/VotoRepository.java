package com.opiweb.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opiweb.app.domain.Voto;

public interface VotoRepository extends JpaRepository<Voto, Long> {
     boolean existsByUsuarioIdAndQuestionId(Long usuarioId, Long questionId);
  
}


