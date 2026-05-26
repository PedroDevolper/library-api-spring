package com.biblioteca.libraryAPI.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record LivroRecord(

        @NotBlank(message = "Titulo do livro em branco") String titulo,
        @NotNull(message = "Ano de publicação em branco") Integer anoPublicacao,

        @NotNull
        Integer autorId

) {
}
