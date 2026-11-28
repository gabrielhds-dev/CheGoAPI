package com.example.chegoAPI.dto.response;

public class RestauranteResponseDTO {
    private Long id;
    private String nome;
    private String imagem;

    public RestauranteResponseDTO(Long id, String nome, String imagem) {
        this.id = id;
        this.nome = nome;
        this.imagem = imagem;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getImagem() {
        return imagem;
    }
}
