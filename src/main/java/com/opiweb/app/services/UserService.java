package com.opiweb.app.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.opiweb.app.domain.Usuario;
import com.opiweb.app.dto.CambioPasswordDTO;
import com.opiweb.app.dto.EditUsuarioFormDTO;
import com.opiweb.app.dto.UsuarioFormDTO;

public interface UserService {

    Usuario añadir(Usuario usuario);

    Usuario añadirDTO(UsuarioFormDTO dto, MultipartFile file);

    List<Usuario> obtenerTodos();

    Usuario obtenerPorId(long id);

    Usuario editar(EditUsuarioFormDTO editUsuarioFormDTO,  MultipartFile file);

    void borrar(Long id);

    Usuario obtenerPorAlias(String username);

    Usuario obtenerUsuarioAutenticado();

    void cambiarPassword(CambioPasswordDTO cambioPasswordDTO);

    List<Usuario> buscarPorUsername(String textoAlias);

}
