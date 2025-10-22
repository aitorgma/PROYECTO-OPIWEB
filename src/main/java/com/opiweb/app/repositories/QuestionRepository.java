package com.opiweb.app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opiweb.app.domain.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByCategoriaIdOrderByTitulo(Long id);
    List<Question> findByTituloContainingIgnoreCase(String titulo);
}
