package org.atividades_spring_boot.domain.repositories;

import org.atividades_spring_boot.domain.entities.Endereco;

import java.util.List;

public interface IEnderecoRepository {
    void save(Endereco endereco);
    Endereco findById(int id);
    List<Endereco> findAll();
    boolean deleteById(int id);
}

