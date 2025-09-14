package com.example.catalog.controller;

import com.example.catalog.model.Filme;
import com.example.catalog.service.FilmeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeService service;

    public FilmeController(FilmeService service) {
        this.service = service;
    }

    // Listar todos
    @GetMapping
    public List<Filme> listarTodos() {
        return service.listarTodos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Filme> buscarPorId(@PathVariable Long id) {
        Optional<Filme> filme = service.buscarPorId(id);
        return filme.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar novo filme
    @PostMapping
    public Filme criar(@RequestBody Filme filme) {
        return service.salvar(filme);
    }

    // Atualizar filme
    @PutMapping("/{id}")
    public ResponseEntity<Filme> atualizar(@PathVariable Long id, @RequestBody Filme filmeAtualizado) {
        Optional<Filme> filmeExistente = service.buscarPorId(id);
        if (filmeExistente.isPresent()) {
            Filme f = filmeExistente.get();
            f.setTitulo(filmeAtualizado.getTitulo());
            f.setDiretor(filmeAtualizado.getDiretor());
            f.setDescricao(filmeAtualizado.getDescricao());
            f.setAno(filmeAtualizado.getAno());
            return ResponseEntity.ok(service.atualizar(f));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Excluir filme
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Optional<Filme> filme = service.buscarPorId(id);
        if (filme.isPresent()) {
            service.excluir(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Busca por múltiplos termos (título OU diretor)
    @GetMapping("/search")
    public List<Filme> search(@RequestParam("q") String query) {
        return service.buscar(query);
    }
}
