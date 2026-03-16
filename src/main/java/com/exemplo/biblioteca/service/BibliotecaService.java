package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Livro;
import com.exemplo.biblioteca.repository.BibliotecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository) {
        this.bibliotecaRepository = bibliotecaRepository;
    }

    public List<Livro> listarTodos() {
        return bibliotecaRepository.findAll();
    }

    // Métodos de filtro para a Atividade 1
    public List<Livro> listarDisponiveis() {
        return bibliotecaRepository.findAll().stream()
                .filter(Livro::getDisponivel)
                .toList();
    }

    public List<Livro> listarIndisponiveis() {
        return bibliotecaRepository.findAll().stream()
                .filter(l -> !l.getDisponivel())
                .toList();
    }

    public Livro cadastrarLivro(Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Título do livro não pode ser vazio");
        }
        if (livro.getDisponivel() == null) livro.setDisponivel(true);
        return bibliotecaRepository.save(livro);
    }

    public void removerLivro(Long id) {
        bibliotecaRepository.deleteById(id);
    }
}