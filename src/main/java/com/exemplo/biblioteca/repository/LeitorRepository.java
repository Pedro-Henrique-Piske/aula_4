package com.exemplo.biblioteca.repository;

import com.exemplo.biblioteca.model.Leitor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class LeitorRepository {

    private final List<Leitor> leitores = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public LeitorRepository() {
        // Já deixei dois leitores cadastrados por padrão para testes, igual você fez no Autor
        save(new Leitor(null, "João Silva", "joao.silva@email.com", "(11) 99999-9999"));
        save(new Leitor(null, "Maria Souza", "maria.souza@email.com", "(21) 88888-8888"));
    }

    public Leitor save(Leitor leitor) {
        if (leitor.getId() == null) {
            leitor.setId(sequence.incrementAndGet());
            leitores.add(leitor);
            return leitor;
        }

        deleteById(leitor.getId());
        leitores.add(leitor);
        return leitor;
    }

    public List<Leitor> findAll() {
        return new ArrayList<>(leitores);
    }

    public Optional<Leitor> findById(Long id) {
        return leitores.stream()
                .filter(leitor -> leitor.getId().equals(id))
                .findFirst();
    }

    public void deleteById(Long id) {
        leitores.removeIf(leitor -> leitor.getId().equals(id));
    }
}