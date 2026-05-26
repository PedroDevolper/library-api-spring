package com.biblioteca.libraryAPI.infra;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice // Spring, esta classe é a responsável por interceptar todos os erros de todos os Controllers
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity tratarErroValidacao(MethodArgumentNotValidException ex) {

        // O "ex" carrega tudo o que deu errado. Vamos extrair a lista de campos inválidos.
        var erros = ex.getFieldErrors();

        // Aqui usamos a inteligência das Collections!
        // Em vez de devolver aquele erro gigante, mapeamos apenas o nome do campo e a mensagem que você escreveu no Record.

        return ResponseEntity.badRequest().body(erros.stream().map(DadosErroValidacao::new).toList());

    }

    private record DadosErroValidacao(String campo, String mensagem){
        public DadosErroValidacao(org.springframework.validation.FieldError error){
            this(error.getField(), error.getDefaultMessage());
        }
    }

    // O Gerente ouve o grito de "Entidade Não Encontrada"
    @ExceptionHandler(jakarta.persistence.EntityNotFoundException.class)
    public ResponseEntity tratarErroEntityNotFound(EntityNotFoundException ex) {

        // Devolve o status 404 limpo e sem mensagem gigante
        return ResponseEntity.notFound().build();
    }


}

