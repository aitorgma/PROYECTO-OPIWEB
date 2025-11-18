package com.opiweb.app.controllers;

import java.util.Map;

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
import org.springframework.web.bind.annotation.ResponseBody;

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

    // Muestra vista listado de encuestas
    @GetMapping("/list")
    public String showList(@RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) String titulo,
            Model model) {

        Map<String, Object> resultado = questionService.listarPreguntasConRespondidas(titulo, categoriaId);

        model.addAttribute("findFormDTO", new FindFormDTO(titulo != null ? titulo : ""));
        model.addAttribute("listaCategoria", categoriaService.obtenerTodos());
        model.addAttribute("listaQuestions", resultado.get("listaQuestions"));
        model.addAttribute("respondidasIds", resultado.get("respondidasIds"));
        model.addAttribute("categoriaSeleccionada", categoriaId);

        return "question/listView";
    }

    // Envío formulario de filtro por título de la encuesta
    @PostMapping("/findByTitulo")
    public String showFindByTituloSubmit(@ModelAttribute("findFormDTO") FindFormDTO findFormDTO, Model model) {

        Map<String, Object> resultado = questionService.listarPreguntasConRespondidas(findFormDTO.titulo(), null);

        model.addAttribute("listaQuestions", resultado.get("listaQuestions"));
        model.addAttribute("respondidasIds", resultado.get("respondidasIds"));
        model.addAttribute("findFormDTO", findFormDTO);
        model.addAttribute("listaCategoria", categoriaService.obtenerTodos());
        model.addAttribute("categoriaSeleccionada", null);

        return "question/listView";
    }

    // Muestra vista listado con filtrado por categoría
    @GetMapping("/findByCategoria/{id}")
    public String showFindByCategoria(@PathVariable Long id, @RequestParam(required = false) String titulo,
            Model model) {

        Map<String, Object> resultado = questionService.listarPreguntasConRespondidas(null, id);

        model.addAttribute("listaQuestions", resultado.get("listaQuestions"));
        model.addAttribute("respondidasIds", resultado.get("respondidasIds"));
        model.addAttribute("findFormDTO", new FindFormDTO(titulo != null ? titulo : ""));
        model.addAttribute("listaCategoria", categoriaService.obtenerTodos());
        model.addAttribute("categoriaSeleccionada", id);

        return "question/listView";
    }

    // Muestra vista con el detalle de cada encuesta
    @GetMapping("/detalle/{id}")
    public String showElement(@PathVariable long id, Model model) {
        Question question = questionService.obtenerPorId(id);
        if (question == null)
            return "redirect:/question/list";
        model.addAttribute("question", question);
        return "question/questionView";
    }

    // Obtiene los datos de cada encuesta para realizar los gráficos
    @GetMapping("/estadistica/{id}")
    @ResponseBody
    public Map<String, Object> getEstadistica(@PathVariable Long id) {
        return questionService.obtenerEstadisticas(id);
    }

    // Muestra vista formulario nueva encuesta
    @GetMapping("/new")
    public String showNew(Model model) {
        model.addAttribute("questionForm", new QuestionFormDTO());
        model.addAttribute("categorias", categoriaService.obtenerTodos());
        return "question/newFormView";
    }

    // Envío de formulario nueva encuesta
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

    // Borrado de encuesta
    @GetMapping("/delete/{id}")
    public String showDelete(@PathVariable long id) {
        questionService.borrar(id);
        return "redirect:/question/list";
    }

}
