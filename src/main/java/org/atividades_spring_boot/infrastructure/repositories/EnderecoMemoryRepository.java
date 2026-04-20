package org.atividades_spring_boot.infrastructure.repositories;

import org.atividades_spring_boot.domain.entities.Contato;
import org.atividades_spring_boot.domain.entities.Endereco;
import org.atividades_spring_boot.domain.repositories.IEnderecoRepository;
import org.atividades_spring_boot.infrastructure.persistence.MemoryContext;

import java.util.List;

public class EnderecoMemoryRepository implements IEnderecoRepository {
    @Override
    public void save(Endereco endereco) {
        MemoryContext.enderecos.add(endereco);
    }

    @Override
    public Endereco findById(int id) {
        return MemoryContext.enderecos.stream()
                .filter(endereco -> endereco.getId() == id)
                .findFirst()
                .orElse(null);

    }

    @Override
    public List<Endereco> findAll() {
        return MemoryContext.enderecos;
    }

    @Override
    public boolean deleteById(int id) {
        return MemoryContext.enderecos.removeIf(endereco -> endereco.getId() == id);
    }
}
