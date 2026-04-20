package org.atividades_spring_boot.infrastructure.repositories;

import org.atividades_spring_boot.domain.repositories.IContatoRepository;
import org.atividades_spring_boot.infrastructure.persistence.MemoryContext;
import org.atividades_spring_boot.domain.entities.Contato;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class ContatoMemoryRepository implements IContatoRepository {
    @Override
    public Contato save(Contato contato) {
        MemoryContext.contatos.add(contato);
        return contato;
    }

    @Override
    public Optional<Contato> findById(Long id) {
        return MemoryContext.contatos.stream()
                .filter(contato -> Objects.equals(contato.getId(), id))
                .findFirst();
    }

    @Override
    public List<Contato> findAll() {
        return MemoryContext.contatos;
    }

    @Override
    public boolean deleteById(int id) {
        return MemoryContext.contatos.removeIf(contato -> contato.getId() == id);
    }

    @Override
    public List<Contato> findByNomeContainingIgnoreCase(String nome) {
        return MemoryContext.contatos.stream()
                .filter(contato -> contato.getNome().toLowerCase().contains(nome.toLowerCase()))
                .toList();
    }
}
