package com.opiweb.app.services;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.opiweb.app.domain.Opcion;
import com.opiweb.app.domain.Question;
import com.opiweb.app.domain.Usuario;
import com.opiweb.app.domain.Voto;
import com.opiweb.app.dto.VotoDTO;
import com.opiweb.app.exceptions.VotoDuplicadoException;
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

    public boolean yaRespondida(long idUser, long idQuestion) {
        return votoRepository.existsByUsuarioIdAndQuestionId(idUser, idQuestion);
    }

    //Método para responder encuesta
    public boolean votar(VotoDTO votoDTO) {
        Usuario usuario = usuarioService.obtenerUsuarioAutenticado();

        // Buscar la pregunta y la opción
        Question question = questionRepository.findById(votoDTO.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Pregunta no encontrada"));

        Opcion opcion = opcionRepository.findById(votoDTO.getOpcionId())
                .orElseThrow(() -> new RuntimeException("Opción no encontrada"));

        // Verificamos si el usuario ya voto
        Voto votoExistente = votoRepository.findByUsuarioIdAndQuestionId(usuario.getId(), question.getId());
        if (votoExistente != null) {
            throw new VotoDuplicadoException(usuario.getUsername(), votoExistente.getOpcion().getRespuesta());
        }

        // Registrar el voto
        Voto voto = new Voto(usuario, question, opcion);
        votoRepository.save(voto);

        // Incrementar contador de votos en la opción
        opcion.setVotos(opcion.getVotos() + 1);
        opcionRepository.save(opcion);

        return true; // voto registrado correctamente

    }

    //Metodo para obtener que votos ha realizado el usuario
    public Set<Long> obtenerIdRespondidas(long idUsuario) {
        return votoRepository.findByUsuarioId(idUsuario)
                .stream()
                .map(v -> v.getQuestion().getId())
                .collect(Collectors.toSet());
    }

}
