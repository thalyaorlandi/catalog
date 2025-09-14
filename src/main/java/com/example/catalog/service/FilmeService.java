package com.example.catalog.service;

import com.example.catalog.model.Filme;
import com.example.catalog.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    // CRUD Básico
    public List<Filme> listarTodos() {
        try {
            return repository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar filmes: ", e);
        }
    }

    public Optional<Filme> buscarPorId(Long id) {
        try {
            return repository.findById(id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar filme com o id: " + id.toString(), e);
        }
    }

    public Filme salvar(Filme filme) {
        try {
            return repository.save(filme);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar o filme: " + e.getMessage(), e);
        }
    }

    public Filme atualizar(Filme filme) {
        try {
            return repository.save(filme);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar o filme: " + e.getMessage(), e);
        }
    }

    public void excluir(Long id) {
        try {
            repository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir filme: " + e.getMessage(), e);
        }
    }

    // Busca por múltiplos termos em título OU diretor
    public List<Filme> buscar(String query) {
        String[] termos = query.toLowerCase().split("\\s+");
        try {
            return repository.findAll().stream()
                    .filter(filme ->
                            java.util.Arrays.stream(termos).allMatch(
                                    termo -> filme.getTitulo().toLowerCase().contains(termo)
                                            || filme.getDiretor().toLowerCase().contains(termo)
                            )
                    )
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir filme: " + e.getMessage(), e);
        }
    }
}
