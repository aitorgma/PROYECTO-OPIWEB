package com.opiweb.app.controllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.opiweb.app.dto.ContactoFormDTO;
import com.opiweb.app.services.EmailService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private EmailService emailService;
 

    @GetMapping({ "/home" })

    public String showHome(Model model) {

        model.addAttribute("anno", LocalDate.now().getYear());

        return "public/homeView";
    }

    @GetMapping({ "/info" })

    public String showInfo(Model model) {
        // Creamos ArrayList con datos aleatorios para incluir algún dato dinámico más
        ArrayList<String> datosCompania = new ArrayList<>(Arrays.asList(
                "Aítor García Martínez",
                "Ciclo Superior Desarrollo de Aplicaciones Web",
                "Modulo: Proyecto"));
        model.addAttribute("datosCompania", datosCompania);

        return "public/infoView";
    }

    @GetMapping("/contacto")
    public String showFormContacto(Model model) {
        ContactoFormDTO formContacto =  new ContactoFormDTO(); 
        formContacto.setTipo(null);
        model.addAttribute("formContacto", formContacto);
        return "public/contactoView";
    }

    @PostMapping("/contacto/submit")
    public String formContactoSubmit(@Valid @ModelAttribute ContactoFormDTO contactoFormDTO,
            BindingResult bindingResult,
            Model model) {
      
        if (bindingResult.hasErrors()) {
            return "public/contactoView";
        }
        try {
            // Plantila para el envío del mail
            String cuerpoMensaje = "<h1>Datos del contacto</h1>" +
                    "<p>Nombre: " + contactoFormDTO.getNombre() + "</p>" +
                    "<p>Email: " + contactoFormDTO.getEmail() + "</p>" +
                    "<p>Tipo de consulta: " + contactoFormDTO.getTipo() + "</p>" +
                    "<p>Comentario: " + contactoFormDTO.getComentarios() + "</p>";
            // Manejamos los datos para el envío del mail
            String destinatario = contactoFormDTO.getEmail(); // Pasamos el mail del forumulario introducido
            String asunto = "Buzón de OPIWEB";
            boolean envioEmail = emailService.sendEmail(destinatario, asunto, cuerpoMensaje);

            if (envioEmail) {
                model.addAttribute("mensaje", "Formulario procesado correctamente. Email enviado.");
            } else {
                model.addAttribute("mensaje", "Formulario procesado, pero hubo un error al enviar el email.");
            }
        } catch (Exception e) {
            model.addAttribute("mensaje", "Hubo un error al procesar el formulario: " + e.getMessage());
        }
        return "public/contactoView";
    }
}