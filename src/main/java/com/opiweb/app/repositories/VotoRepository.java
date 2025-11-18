package com.opiweb.app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opiweb.app.domain.Voto;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByUsuarioIdAndQuestionId(Long usuarioId, Long questionId);

    Voto findByUsuarioIdAndQuestionId(Long usuarioId, Long questionId);

    List<Voto> findByUsuarioId(Long usuarioId);
}
