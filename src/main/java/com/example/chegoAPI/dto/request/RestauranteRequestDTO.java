package com.example.chegoAPI.dto.request;

public class RestauranteRequestDTO {
    private String nome;
    private String imagem;

    public String getNome() {
        return nome;
    }

    public String getImagem() {
        return imagem;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}
