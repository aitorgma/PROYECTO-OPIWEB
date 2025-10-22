package com.opiweb.app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.opiweb.app.domain.Question;
import com.opiweb.app.dto.VotoDTO;
import com.opiweb.app.services.QuestionService;
import com.opiweb.app.services.VotoService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/encuesta")
public class VotoController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private VotoService votoService;
    

    @GetMapping("/responder/{id}")
    public String showFormEncuesta(@PathVariable long id, Model model) {
        Question question = questionService.obtenerPorId(id);
        if (question == null)
            return "redirect:/question/list";

        model.addAttribute("question", question);
        model.addAttribute("votoDTO", new VotoDTO(id, null));
        return "question/responderEncuestaView";
    }

    @PostMapping("/responder/{id}/submit")
    public String formEncuestaSubmit(@PathVariable long id,
            @Valid @ModelAttribute("votoDTO") VotoDTO votoDTO,
            BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            Question question = questionService.obtenerPorId(id);
            model.addAttribute("question", question);
            return "question/responderEncuestaView";
        }

        try {
            votoService.votar(votoDTO);
            System.out.println("Voto registrado correctamente");
        } catch (RuntimeException e) {
            System.out.println("Error al registrar voto: {}");
            Question question = questionService.obtenerPorId(id);
            model.addAttribute("question", question);
            return "question/responderEncuestaView";
        }
        return "redirect:/question/detalle/" + id;
    }
}
