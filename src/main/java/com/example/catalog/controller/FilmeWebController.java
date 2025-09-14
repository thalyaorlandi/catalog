package com.example.catalog.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.catalog.model.Filme;
import com.example.catalog.service.FilmeService;

@Controller
@RequestMapping("/filmes")
public class FilmeWebController {

    private final FilmeService service;

    public FilmeWebController(FilmeService service) {
        this.service = service;
    }

    // Página de listagem de filmes
    @GetMapping("/web")
    public String listarFilmes(@RequestParam(value = "q", required = false) String query, Model model) {
        List<Filme> filmes;
        if (query != null && !query.isEmpty()) {
            filmes = service.buscar(query);
        } else {
            filmes = service.listarTodos();
        }
        model.addAttribute("filmes", filmes);
        model.addAttribute("query", query);
        return "filmes/listar";
    }

    // Página de cadastro/edição
    @GetMapping("/web/form")
    public String formulario(@RequestParam(value = "id", required = false) Long id, Model model) {
        Filme filme = (id != null) ? service.buscarPorId(id).orElse(new Filme()) : new Filme();
        model.addAttribute("filme", filme);
        return "filmes/formulario";
    }

    @PostMapping("/web/salvar")
    public String salvarFilme(
            @Valid @ModelAttribute("filme") Filme filme,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "filmes/formulario";
        }

        service.salvar(filme);
        return "redirect:/filmes/web";
    }

    // Excluir filme
    @GetMapping("/web/excluir")
    public String excluirFilme(@RequestParam("id") Long id) {
        service.excluir(id);
        return "redirect:/filmes/web";
    }
}
