package com.opiweb.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.opiweb.app.domain.Provincia;
import com.opiweb.app.domain.Rol;
import com.opiweb.app.domain.Usuario;
import com.opiweb.app.dto.CambioPasswordDTO;
import com.opiweb.app.dto.EditUsuarioFormDTO;
import com.opiweb.app.dto.UsuarioFormDTO;
import com.opiweb.app.exceptions.UsuarioNotFoundException;
import com.opiweb.app.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ProvinciaService provinciaService;
    @Autowired
    private FileStorageService fileStorageService;

    @Override
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Override
    public Usuario obtenerPorId(long id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));
    }

    @Override
    public Usuario obtenerPorAlias(String username) {
        return usuarioRepository.findByUsername(username).orElseThrow(() -> new UsuarioNotFoundException(username));
    }

    @Override
    public List<Usuario> buscarPorUsername(String textoAlias) {
        return usuarioRepository.findByUsernameContainingIgnoreCase(textoAlias);
    }

    // Método para obtener el usuario que está logueado
    @Override
    public Usuario obtenerUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated() &&
                !(authentication instanceof AnonymousAuthenticationToken)) {

            String username = authentication.getName();
            return obtenerPorAlias(username);
        } else {
            throw new RuntimeException("Debe estar autenticado para realizar esta acción");
        }
    }

    // Metodo para añadir usuario solo utilizado para crear el administrador en el
    // CommandLineRunner
    @Override
    public Usuario añadir(Usuario usuario) {
        try {
            if (usuarioRepository.existsByUsername(usuario.getUsername())) {
                throw new RuntimeException("El nombre de usuario ya está en uso.");
            }
            // Se encripta la contraseña
            String passCrypted = passwordEncoder.encode(usuario.getPassword());
            usuario.setPassword(passCrypted);
            return usuarioRepository.save(usuario);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Este usuario ya existe");
        }
    }

    // Método para añadir un nuevo usuario
    @Override
    public Usuario añadirDTO(UsuarioFormDTO dto, MultipartFile file) {
        try {

            if (usuarioRepository.existsByUsername(dto.getUsername())) {
                throw new RuntimeException("El alias de usuario ya está en uso.");
            }

            Usuario usuario = new Usuario();
            usuario.setUsername(dto.getUsername());
            usuario.setNombre(dto.getNombre());
            usuario.setPrimerApellido(dto.getPrimerApellido());
            usuario.setSegundoApellido(dto.getSegundoApellido());
            usuario.setDni(dto.getDni());
            usuario.setFecha_nacimiento(dto.getFecha_nacimiento());
            usuario.setEmail(dto.getEmail());
            Provincia provincia = provinciaService.obtenerPorId(dto.getProvinciaId());
            usuario.setProvincia(provincia);
            String passCrypted = passwordEncoder.encode(dto.getPassword());
            usuario.setPassword(passCrypted);
            if (file != null && !file.isEmpty()) {
                String nombreImagen = fileStorageService.store(file);
                usuario.setImagenPerfil(nombreImagen);
            } else {
                usuario.setImagenPerfil("general.PNG");
            }
            usuario.setRol(Rol.USER);
            return usuarioRepository.save(usuario);
        } catch (

        DataIntegrityViolationException e) {
            throw new RuntimeException("El DNI ya ha sido registrado. El usuario ya existe");
        }
    }

    // Método para editar el usuario
    @Override
    public Usuario editar(EditUsuarioFormDTO editUsuarioFormDTO, MultipartFile file) {
        Usuario usuarioAutenticado = obtenerUsuarioAutenticado();

        // Si el username se modifica comprobamos que el nuevo no esté en uso
        if (!usuarioAutenticado.getUsername().equals(editUsuarioFormDTO.getUsername())
                && usuarioRepository.existsByUsername(editUsuarioFormDTO.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está en uso.");
        }

        usuarioAutenticado.setNombre(editUsuarioFormDTO.getNombre());
        usuarioAutenticado.setUsername(editUsuarioFormDTO.getUsername());
        usuarioAutenticado.setEmail(editUsuarioFormDTO.getEmail());
        Provincia provincia = provinciaService.obtenerPorId(editUsuarioFormDTO.getProvinciaId());
        usuarioAutenticado.setProvincia(provincia);

        if (!file.isEmpty()) {
            try {
                String nombreImagen = fileStorageService.store(file);
                usuarioAutenticado.setImagenPerfil(nombreImagen);
            } catch (RuntimeException e) {
                throw new RuntimeException("Error al guardar la imagen", e);
            }
        }
        return usuarioRepository.save(usuarioAutenticado);
    }

    // Método para eliminar un usuario
    @Override
    public void borrar(Long id) {
        usuarioRepository.deleteById(id);
    }

    // Método para editar la contraseña
    @Override
    public void cambiarPassword(CambioPasswordDTO cambioPasswordDTO) {
        Usuario usuarioAutenticado = obtenerUsuarioAutenticado();

        // Comprobamos si la contraseña actual es correcta
        if (!passwordEncoder.matches(cambioPasswordDTO.getPasswordActual(),
                usuarioAutenticado.getPassword())) {
            throw new RuntimeException("La contraseña actual es incorrecta.");
        }

        // Comprobamos que las nuevas contraseñas coincidan
        if (!cambioPasswordDTO.getNuevaPassword().equals(cambioPasswordDTO.getConfirmarPassword())) {
            throw new RuntimeException("Las contraseñas no coinciden.");
        }

        // Guardamos la nueva contraseña encriptada al igual que en el registro
        usuarioAutenticado.setPassword(passwordEncoder.encode(cambioPasswordDTO.getNuevaPassword()));
        usuarioRepository.save(usuarioAutenticado);
    }
}
