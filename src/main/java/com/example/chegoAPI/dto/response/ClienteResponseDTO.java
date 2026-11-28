package com.example.chegoAPI.dto.response;

public class ClienteResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String endereco;

    public ClienteResponseDTO(Long id, String nome, String email, String endereco) {
        this.id = id;
        this.nome = nome;
        this.email = email;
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

    public String getEndereco() {
        return endereco;
    }
}
