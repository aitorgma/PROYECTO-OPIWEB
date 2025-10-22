package com.opiweb.app.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opiweb.app.domain.Opcion;
import com.opiweb.app.domain.Question;
import com.opiweb.app.domain.Usuario;
import com.opiweb.app.domain.Voto;
import com.opiweb.app.dto.VotoDTO;
import com.opiweb.app.repositories.OpcionRepository;
import com.opiweb.app.repositories.QuestionRepository;
import com.opiweb.app.repositories.VotoRepository;

@Service
public class VotoService {
    @Autowired
    private VotoRepository votoRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private OpcionRepository opcionRepository;

    @Autowired
    private UserService usuarioService;

    public boolean votar(VotoDTO votoDTO) {
        Usuario usuario = usuarioService.obtenerUsuarioAutenticado();

        // Buscar la pregunta y la opción
  Question question = questionRepository.findById(votoDTO.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Pregunta no encontrada"));

        Opcion opcion = opcionRepository.findById(votoDTO.getOpcionId())
                .orElseThrow(() -> new RuntimeException("Opción no encontrada"));

                    // Verificamos si el usuario ya votó
        if (votoRepository.existsByUsuarioIdAndQuestionId(usuario.getId(), question.getId())) {
            throw new RuntimeException("Ya ha votado en esta encuesta");}

        // Registrar el voto
        Voto voto = new Voto(usuario, question, opcion);
        votoRepository.save(voto);

        // Incrementar contador de votos en la opción
        opcion.setVotos(opcion.getVotos() + 1);
        opcionRepository.save(opcion);

        return true; // voto registrado correctamente

    }

}
