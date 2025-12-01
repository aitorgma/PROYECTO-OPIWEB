package com.opiweb.app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.opiweb.app.domain.Usuario;
import com.opiweb.app.dto.CambioPasswordDTO;
import com.opiweb.app.dto.EditUsuarioFormDTO;
import com.opiweb.app.dto.FindFormDTO;
import com.opiweb.app.dto.UsuarioFormDTO;
import com.opiweb.app.services.FileStorageService;
import com.opiweb.app.services.ProvinciaService;
import com.opiweb.app.services.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService usuarioService;

    @Autowired
    private ProvinciaService provinciaService;

    @Autowired
    private FileStorageService fileStorageService;

    // Muestra listado de los usuarios registrados
    @GetMapping({ "/list" })
    public String showList(Model model) {
        model.addAttribute("listaUsuarios", usuarioService.obtenerTodos());
        model.addAttribute("findFormDTO", new FindFormDTO(""));
        return "user/listView";
    }

    // Envío formulario de filtrado por alias
    @PostMapping("/findByName")
    public String showFindByNameSubmit(FindFormDTO findFormDTO, Model model) {
        model.addAttribute("listaUsuarios", usuarioService.buscarPorUsername(findFormDTO.titulo()));
        model.addAttribute("findForm", findFormDTO);
        return "user/listView";
    }

    // Muestra vista con los datos del usuario conectado
    @GetMapping("/detalle")
    public String showDetalle(Model model) {
        Usuario usuario = usuarioService.obtenerUsuarioAutenticado();
        model.addAttribute("usuario", usuario);
        return "user/detalleView";
    }

    // Muestra vista con los datos del usuario seleccionado (solo admin)
    @GetMapping("/detalleUser/{id}")
    public String showDetalleUser(Model model, @PathVariable long id) {
        Usuario usuario = usuarioService.obtenerPorId(id);
        model.addAttribute("usuario", usuario);
        return "user/detalleView";
    }

    // Muestra formulario nuevo usuario
    @GetMapping("/new")
    public String showNew(Model model) {
        model.addAttribute("usuarioForm", new UsuarioFormDTO());
        model.addAttribute("provincias", provinciaService.obtenerTodos());
        return "user/newFormView";
    }

    // Envío formulario nuevo usuario
    @PostMapping("/new/submit")
    public String showNewSubmit(
            @Valid @ModelAttribute("usuarioForm") UsuarioFormDTO usuarioFormDTO,
            @RequestParam MultipartFile file,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "user/newFormView";
        }

        try {
            usuarioService.añadirDTO(usuarioFormDTO, file);
            return "redirect:/signin"; // Se crea usuario nuevo y se redirige a la vista de logueo
        } catch (RuntimeException e) {
            model.addAttribute("errorMensaje", e.getMessage());
            model.addAttribute("usuarioForm", usuarioFormDTO);
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "user/newFormView";
        }
    }

    // Muestra formulario edición datos usuario conectado, recuperando los
    // existentes
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        Usuario usuarioAutenticado = usuarioService.obtenerUsuarioAutenticado();

        if (usuarioAutenticado != null) {
            // Recuperamos datos para enviar a la vista
            EditUsuarioFormDTO editUsuarioForm = new EditUsuarioFormDTO(
                    usuarioAutenticado.getUsername(),
                    usuarioAutenticado.getNombre(),
                    usuarioAutenticado.getEmail(),
                    usuarioAutenticado.getProvincia().getId(),
                    usuarioAutenticado.getImagenPerfil());
            model.addAttribute("editUsuarioForm", editUsuarioForm);
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "user/editFormView";
        } else {
            return "redirect:/user/detalle";
        }

    }

    // Envío formulario edición de datos usuario
    @PostMapping("/edit/submit")
    public String showEditSubmit(
            @Valid @ModelAttribute EditUsuarioFormDTO editUsuarioFormDTO,
            BindingResult bindingResult,
            @RequestParam MultipartFile file,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "usuarios/editPasswordView";
        }
        try {
            usuarioService.editar(editUsuarioFormDTO, file);
            return "redirect:/user/detalle"; // Finaliza con éxito se redirige a datos del usuario
        } catch (RuntimeException e) {
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            model.addAttribute("errorMensaje", e.getMessage());
            return "usuarios/editPasswordView";
        }
    }

    // Muestra formulario cambio de contraseña del usuario conectado
    @GetMapping("/editPWD")
    public String showCambiarPassword(Model model) {
        Usuario usuarioAutenticado = usuarioService.obtenerUsuarioAutenticado();

        if (usuarioAutenticado != null) {
            model.addAttribute("cambioPasswordDTO", new CambioPasswordDTO());
            return "user/editPasswordView";
        } else {
            return "redirect:/user/detalle";
        }
    }

    // Envío formulario cambio de contraseña
    @PostMapping("/editPWD/submit")
    public String showCambiarPasswordSubmit(
            @Valid @ModelAttribute CambioPasswordDTO cambioPasswordDTO,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "user/editPasswordView";
        }
        try {
            usuarioService.cambiarPassword(cambioPasswordDTO);
            return "redirect:/user/detalle"; // Finaliza con exito se redirige a datos del usuario
        } catch (RuntimeException e) {
            model.addAttribute("errorMensaje", e.getMessage());
            return "user/editPasswordView";
        }
    }

    // Eliminar usuario
    @GetMapping("/delete/{id}")
    public String showDelete(@PathVariable long id) {
        usuarioService.borrar(id);
        return "redirect:/user/list";
    }

    // Devuelve la imagen del usuario
    @GetMapping("/files/{filename:.+}")
    @ResponseBody
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = fileStorageService.loadAsResource(filename);
        return ResponseEntity.ok().body(file);
    }
}