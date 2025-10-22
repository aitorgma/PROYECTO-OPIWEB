package com.opiweb.app.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.opiweb.app.domain.Categoria;
import com.opiweb.app.domain.Question;
import com.opiweb.app.dto.FindFormDTO;
import com.opiweb.app.dto.QuestionFormDTO;
import com.opiweb.app.services.CategoriaService;
import com.opiweb.app.services.QuestionService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private CategoriaService categoriaService;

   
       @GetMapping("/list")
    public String showList(@RequestParam(required = false) Long categoriaId, Model model) {

        model.addAttribute("findFormDTO", new FindFormDTO(""));

        List<Categoria> categorias = categoriaService.obtenerTodos();
        model.addAttribute("listaCategoria", categorias);

        if (categoriaId != null) {
            model.addAttribute("listaQuestions", questionService.buscarPorCategoria(categoriaId));
            model.addAttribute("categoriaSeleccionada", categoriaId);
        } else {
            model.addAttribute("listaQuestions", questionService.obtenerTodos());
            model.addAttribute("categoriaSeleccionada", null);
        }

        return "question/listView";
    }

     @PostMapping("/findByTitulo")
    public String showFindByTituloSubmit(@ModelAttribute("findFormDTO") FindFormDTO findFormDTO, Model model) {

        model.addAttribute("listaQuestions",
                questionService.buscarPorTitulo(findFormDTO.titulo()));

        model.addAttribute("findFormDTO", findFormDTO);
        model.addAttribute("listaCategoria", categoriaService.obtenerTodos());
        model.addAttribute("categoriaSeleccionada", null);

        return "question/listView";
    }

   @GetMapping("/findByCategoria/{id}")
    public String showFindByCategoria(@PathVariable Long id, Model model) {

        model.addAttribute("listaQuestions", questionService.buscarPorCategoria(id));
        model.addAttribute("listaCategoria", categoriaService.obtenerTodos());
        model.addAttribute("categoriaSeleccionada", id);
        model.addAttribute("findFormDTO", new FindFormDTO(""));

        return "question/listView";
    }

    @GetMapping("/detalle/{id}")
    public String showElement(@PathVariable long id, Model model) {
        Question question = questionService.obtenerPorId(id);
        if (question == null)
            return "redirect:/question/list";
        model.addAttribute("question", question);
        return "question/questionView";
    }

    @GetMapping("/new")
    public String showNew(Model model) {
        model.addAttribute("questionForm", new QuestionFormDTO());
        model.addAttribute("categorias", categoriaService.obtenerTodos());
        return "question/newFormView";
    }

    @PostMapping("/new/submit")
    public String showNewSubmit(@Valid QuestionFormDTO questionForm,
            BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors())
            return "redirect:/question/new";
        try {
            questionService.añadir(
                    questionForm.getTitulo(),
                    questionForm.getPregunta(),
                    questionForm.getCategoriaId(),
                    questionForm.getOpciones());
            return "redirect:/question/list";
        } catch (RuntimeException e) {
            model.addAttribute("errorMensaje", e.getMessage());
            model.addAttribute("questionForm", questionForm);
            return "newFormView";
        }

    }

    @GetMapping("/delete/{id}")
    public String showDelete(@PathVariable long id) {
        questionService.borrar(id);
        return "redirect:/question/list";
    }

}
