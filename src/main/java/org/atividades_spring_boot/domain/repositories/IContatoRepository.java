package org.atividades_spring_boot.domain.repositories;

import org.atividades_spring_boot.domain.entities.Contato;

import java.util.List;
import java.util.Optional;

public interface IContatoRepository {
    Contato save(Contato contato);
    Optional<Contato> findById(Long id);
    List<Contato> findAll();
    boolean deleteById(int id);
    List<Contato> findByNomeContainingIgnoreCase(String nome);
}
