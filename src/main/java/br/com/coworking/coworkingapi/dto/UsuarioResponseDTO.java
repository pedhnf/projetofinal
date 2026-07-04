package br.com.coworking.coworkingapi.dto;

import br.com.coworking.coworkingapi.entity.Endereco;

public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private Endereco endereco;

    public UsuarioResponseDTO(Long id,
                              String nome,
                              String email,
                              String telefone,
                              Endereco endereco) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }
}