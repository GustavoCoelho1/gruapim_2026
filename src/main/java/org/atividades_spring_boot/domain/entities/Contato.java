package org.atividades_spring_boot.domain.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Contato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Desafio 2: Anotações de validação garantem que os dados estejam corretos antes de salvar
    @NotBlank(message = "O nome não pode estar vazio")
    private String nome;

    @NotBlank(message = "O telefone não pode estar vazio")
    @Size(min = 8, max = 15, message = "O telefone deve ter entre 8 e 15 caracteres")
    private String telefone;

    @NotBlank(message = "O e-mail não pode estar vazio")
    @Email(message = "O e-mail deve ter um formato válido")
    private String email;

    // Desafio 1: Relação 1:N com Endereços.
    @OneToMany(mappedBy = "contato", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Endereco> enderecos = new ArrayList<>();

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Endereco> getEnderecoes() { return enderecos; }
    public void setEnderecoes(List<Endereco> enderecos) { this.enderecos = enderecos; }
}