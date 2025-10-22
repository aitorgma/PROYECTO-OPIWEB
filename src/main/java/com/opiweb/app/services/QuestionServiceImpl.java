package com.opiweb.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.opiweb.app.domain.Categoria;
import com.opiweb.app.domain.Opcion;
import com.opiweb.app.domain.Question;
import com.opiweb.app.repositories.CategoriaRepository;
import com.opiweb.app.repositories.OpcionRepository;
import com.opiweb.app.repositories.QuestionRepository;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private OpcionRepository opcionRepository;

    @Override
    public List<Question> obtenerTodos() {
        return questionRepository.findAll(Sort.by(Sort.Direction.ASC, "titulo"));
    }

    @Override
    public Question obtenerPorId(Long id) {
        return questionRepository.findById(id).orElse(null);
    }

    @Override
    public List<Question> buscarPorCategoria(Long id) {
        return questionRepository.findByCategoriaIdOrderByTitulo(id);
    }

     @Override
    public List<Question> buscarPorTitulo(String textoTitulo) {
        return questionRepository.findByTituloContainingIgnoreCase(textoTitulo);
    }

    @Override
    public Question añadir(String titulo, String pregunta, Long categoriaId, List<String> opciones) {

        // Buscar la categoría (lanza excepción si no existe)
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada con ID: " + categoriaId));

        // Crear la pregunta
        Question nuevaPregunta = new Question();
        nuevaPregunta.setTitulo(titulo);
        nuevaPregunta.setPregunta(pregunta);
        nuevaPregunta.setCategoria(categoria);

        // Guardar la pregunta
        Question preguntaGuardada = questionRepository.save(nuevaPregunta);

        // Crear y guardar las opciones asociadas
        for (String textoOpcion : opciones) {
            Opcion opcion = new Opcion();
            opcion.setRespuesta(textoOpcion);
            opcion.setQuestion(preguntaGuardada);
            opcionRepository.save(opcion);
        }

        return preguntaGuardada;
    }

    @Override
    public void borrar(Long id) {
        questionRepository.deleteById(id);
    }

    @Override
    public void registrarRespuesta(Long questionId, Long opcionId) {
        // Verificar que la pregunta existe
        Question question = questionRepository.findById(questionId).orElse(null);
        if (question == null) {
            throw new IllegalArgumentException("La pregunta no existe");
        }

        // Buscar la opción correspondiente
        Opcion opcion = opcionRepository.findById(opcionId).orElse(null);
        if (opcion == null || !opcion.getQuestion().getId().equals(questionId)) {
            throw new IllegalArgumentException("La opción no pertenece a la pregunta");
        }

        // Incrementar el contador de votos
        opcion.setVotos(opcion.getVotos() + 1);

        // Guardar la opción actualizada
        opcionRepository.save(opcion);
    }
}
