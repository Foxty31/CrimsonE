package com.crimsone.camps.controller;

import com.crimsone.camps.model.Usuario;
import com.crimsone.camps.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UsuarioService service;

    public AuthController(UsuarioService service){
        this.service = service;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/cadastro")
    public String cadastroForm(){
        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String cadastrar(
            @RequestParam String nome,
            @RequestParam String email,
            @RequestParam String senha,
            Model model, RedirectAttributes redirectAttributes){
        try {
            service.cadastrar(nome, email, senha);
            return "redirect:/login?cadastrado";
        } catch (IllegalArgumentException e){
            model.addAttribute("erro", e.getMessage());
            return "cadastro";
        }
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

}

