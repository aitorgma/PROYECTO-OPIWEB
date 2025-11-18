package com.opiweb.app.services;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opiweb.app.domain.Categoria;
import com.opiweb.app.domain.Opcion;
import com.opiweb.app.domain.Question;
import com.opiweb.app.domain.Usuario;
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
    @Autowired
    private UserService usuarioService;
    @Autowired
    private VotoService votoService;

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

    //Método añadir nueva Question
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

    //Eliminar question
    @Override
    public void borrar(Long id) {
        questionRepository.deleteById(id);
    }

    // Método para listar preguntas filtradas por título o categoría y devolver Set de respondidas
    @Override
    public Map<String, Object> listarPreguntasConRespondidas(String titulo, Long categoriaId) {
       
        Usuario usuarioActual;
        try {
            usuarioActual = usuarioService.obtenerUsuarioAutenticado();
        } catch (Exception e) {
            // Si no hay un usuario logueado devolvemos null para que no salte exception y permita continuar
            usuarioActual = null;
        }

        // Filtramos las preguntas por categoría o texto en título
        List<Question> listaQuestions;
        if (categoriaId != null) {
            listaQuestions = questionRepository.findByCategoriaIdOrderByTitulo(categoriaId);
        } else if (titulo != null && !titulo.isEmpty()) {
            listaQuestions = questionRepository.findByTituloContainingIgnoreCase(titulo);
        } else {
            listaQuestions = questionRepository.findAll(Sort.by(Sort.Direction.ASC, "titulo"));
        }

        // Creamos un Set de ids de preguntas respondidas
        Set<Long> idsRespondidas = new HashSet<>();
        if (usuarioActual != null) {
            idsRespondidas = votoService.obtenerIdRespondidas(usuarioActual.getId());
        }

        // Devolver todo en un Map
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("listaQuestions", listaQuestions);
        resultado.put("respondidasIds", idsRespondidas);

        return resultado;
    }

    //Método para realizar las gráficas
    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> obtenerEstadisticas(Long id) {
        Question question = questionRepository.findById(id).orElse(null);

        if (question == null) {
            return Map.of("error", "Pregunta no encontrada");
        }
        //Creamos una lista de maps donde cada mapa representa una opción de la encuesta con su texto y voto
        List<Map<String, Object>> opciones = question.getOpciones().stream()
                .map(opcion -> {
                    Map<String, Object> m = new HashMap<>();
                    m.put("texto", opcion.getRespuesta());
                    m.put("votos", opcion.getVotos());
                    return m;
                })
                .collect(Collectors.toList());

        //Obtenemos el total de los votos
        int totalVotos = opciones.stream()
                .mapToInt(opcion -> ((Number) opcion.get("votos")).intValue())
                .sum();

        return Map.of(
                "titulo", question.getTitulo(),
                "totalVotos", totalVotos,
                "opciones", opciones);
    }
}
