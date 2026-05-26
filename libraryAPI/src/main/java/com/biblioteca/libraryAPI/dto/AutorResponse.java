package com.biblioteca.libraryAPI.dto;

import com.biblioteca.libraryAPI.entity.Autor;

import java.util.List;

public record AutorResponse(Integer id, String nome,String nacionalidade, List<LivroResponse> livros) {
    public AutorResponse(Autor autor){
        this(
                autor.getId(),
                autor.getNome(),
                autor.getNacionalidade(),

                autor.getLivros() != null ? autor.getLivros().stream().map(LivroResponse::new).toList():List.of()
        );

    }

}
