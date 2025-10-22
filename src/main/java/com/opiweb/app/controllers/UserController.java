package com.opiweb.app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.opiweb.app.dto.UsuarioFormDTO;
import com.opiweb.app.services.FileStorageService;
import com.opiweb.app.services.ProvinciaService;
import com.opiweb.app.services.UserService;

import org.springframework.core.io.Resource;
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

    @GetMapping({ "/list" })
    public String showList(Model model) {
        model.addAttribute("listaUsuarios", usuarioService.obtenerTodos());
        return "user/listView";
    }

    @GetMapping("/detalle")
    public String showDetalle(Model model) {
        Usuario usuario = usuarioService.obtenerUsuarioAutenticado();
        model.addAttribute("usuario", usuario);
        return "user/detalleView";
    }

    @GetMapping("/new")
    public String showNew(Model model) {
        model.addAttribute("usuarioForm", new UsuarioFormDTO());
        model.addAttribute("provincias", provinciaService.obtenerTodos());
        return "user/newFormView";
    }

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
            return "redirect:/signin";
        } catch (RuntimeException e) {
            model.addAttribute("errorMensaje", e.getMessage());
            model.addAttribute("usuarioForm", usuarioFormDTO);
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "user/newFormView";
        }
    }

    @GetMapping("/edit")
    public String showEditForm(Model model) {
       Usuario usuarioAutenticado = usuarioService.obtenerUsuarioAutenticado();

        if (usuarioAutenticado != null) {
           
        EditUsuarioFormDTO editUsuarioForm = new EditUsuarioFormDTO(
            usuarioAutenticado.getUsername(),
            usuarioAutenticado.getNombre(),
            usuarioAutenticado.getEmail(),
            usuarioAutenticado.getProvincia().getId(),
            usuarioAutenticado.getImagenPerfil()
        );
            model.addAttribute("editUsuarioForm", editUsuarioForm);
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "user/editFormView";
        } else {
            return "redirect:/user/detalle";
        }
    }

    @PostMapping("/edit/submit")
    public String showEditSubmit(@Valid @ModelAttribute EditUsuarioFormDTO editUsuarioFormDTO,
            BindingResult bindingResult, @RequestParam MultipartFile file, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            return "usuarios/editPasswordView";
        }
        try {
            usuarioService.editar(editUsuarioFormDTO, file);
            return "redirect:/user/detalle";
        } catch (RuntimeException e) {
            model.addAttribute("provincias", provinciaService.obtenerTodos());
            model.addAttribute("errorMensaje", e.getMessage());
            return "usuarios/editPasswordView";
        }
    }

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

    @PostMapping("/editPWD/submit")
    public String showCambiarPasswordSubmit(
            @Valid @ModelAttribute CambioPasswordDTO cambioPasswordDTO,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "usuarios/editPasswordView";
        }
        try {
            usuarioService.cambiarPassword(cambioPasswordDTO);
            return "redirect:/user/detalle";
        } catch (RuntimeException e) {
            model.addAttribute("errorMensaje", e.getMessage());
            return "usuarios/editPasswordView";
        }
    }

    @GetMapping("/delete/{id}")
    public String showDelete(@PathVariable long id) {
        usuarioService.borrar(id);
        return "redirect:/user/list";
    }

    @GetMapping("/files/{filename:.+}")
    @ResponseBody
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {
        Resource file = fileStorageService.loadAsResource(filename);
        return ResponseEntity.ok().body(file);
    }
}