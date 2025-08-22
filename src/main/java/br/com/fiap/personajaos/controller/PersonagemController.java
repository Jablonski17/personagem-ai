package br.com.fiap.personajaos.controller;

import br.com.fiap.personajaos.model.Personagem;
import br.com.fiap.personajaos.model.Species;
import br.com.fiap.personajaos.repository.PersonagemRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.RequestContextUtils;

@Controller
@RequiredArgsConstructor
@RequestMapping("/personagem")
public class PersonagemController {

    private final PersonagemRepository repository;

    @GetMapping("/novo")
    public String form(Personagem personagem, Model model, HttpServletRequest request) {
        model.addAttribute("speciesOptions", Species.values());
        model.addAttribute("lang", RequestContextUtils.getLocale(request).getLanguage());
        return "personagem/form";
    }

    @PostMapping("/novo")
    public String submit(@Valid Personagem personagem, BindingResult result, Model model, HttpServletRequest request) {
        if (result.hasErrors()) {
            model.addAttribute("speciesOptions", Species.values());
            model.addAttribute("lang", RequestContextUtils.getLocale(request).getLanguage());
            return "personagem/form";
        }
        repository.save(personagem);
        return "redirect:/personagem/novo?success";
    }

    @GetMapping
    public String listar(Model model, HttpServletRequest request) {
        model.addAttribute("personagens", repository.findAll());
        model.addAttribute("lang", RequestContextUtils.getLocale(request).getLanguage());
        return "personagem/lista";
    }
}
