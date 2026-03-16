package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Leitor;
import com.exemplo.biblioteca.repository.LeitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class LeitorService {

    private final LeitorRepository leitorRepository;

    public LeitorService(LeitorRepository leitorRepository) {
        this.leitorRepository = leitorRepository;
    }

    public Leitor cadastrarLeitor(Leitor leitor) {
        if (leitor.getNome() == null || leitor.getNome().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Nome do leitor não pode ser vazio");
        }
        return leitorRepository.save(leitor);
    }

    public List<Leitor> listarTodos() {
        return leitorRepository.findAll();
    }

    public Leitor buscarPorId(Long id) {
        return leitorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Leitor não encontrado"));
    }

    public void removerLeitor(Long id) {
        buscarPorId(id);
        leitorRepository.deleteById(id);
    }
}