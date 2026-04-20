package org.atividades_spring_boot.infrastructure.persistence;

import org.atividades_spring_boot.domain.entities.Contato;
import org.atividades_spring_boot.domain.entities.Endereco;

import java.util.ArrayList;
import java.util.List;

public class MemoryContext {
    private static MemoryContext instance;

    private MemoryContext() {
    }

    public static MemoryContext getInstance() {
        if (instance == null) {
            instance = new MemoryContext();
        }
        return instance;
    }

    public static final List<Contato> contatos = new ArrayList<>();
    public static final List<Endereco> enderecos = new ArrayList<>();
}