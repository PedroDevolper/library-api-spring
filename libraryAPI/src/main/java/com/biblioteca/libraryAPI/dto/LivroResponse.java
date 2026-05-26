package com.biblioteca.libraryAPI.dto;

import com.biblioteca.libraryAPI.entity.Livro;

public record LivroResponse(Integer id, String titulo, Integer anoPublicacao) {

    public LivroResponse(Livro livro){
        this(livro.getId(),livro.getTitulo(),livro.getAnoPublicacao());
    }
}
