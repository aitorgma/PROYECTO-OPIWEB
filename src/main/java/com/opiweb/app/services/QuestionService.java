package com.opiweb.app.services;

import java.util.List;
import java.util.Map;

import com.opiweb.app.domain.Question;

public interface QuestionService {

    List<Question> obtenerTodos();

    Question obtenerPorId(Long id);

    List<Question> buscarPorCategoria(Long id);

    List<Question> buscarPorTitulo(String textoTitulo);

    Question añadir(String titulo, String pregunta, Long categoriaId, List<String> opciones);

    void borrar(Long id);

    Map<String, Object> listarPreguntasConRespondidas(String titulo, Long categoriaId);

    Map<String, Object> obtenerEstadisticas(Long id);
}
