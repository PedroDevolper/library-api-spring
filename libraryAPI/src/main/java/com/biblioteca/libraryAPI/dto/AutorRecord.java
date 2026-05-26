package com.biblioteca.libraryAPI.dto;

import jakarta.validation.constraints.NotBlank;

public record AutorRecord(

        @NotBlank(message = "Nome do autor em branco") String nome,
        @NotBlank(message = "Nacionalidade do autor em branco") String nacionalidade
) {
}
