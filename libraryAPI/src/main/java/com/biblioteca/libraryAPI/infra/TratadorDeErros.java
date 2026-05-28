package com.biblioteca.libraryAPI.infra;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // Avisa o Spring que esta classe vai tratar os erros de todos os Controllers
public class TratadorDeErros {

    // 1. Tratamento para o Erro 404 (Registo não encontrado)
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity tratarError404() {

        // Quando o JPA não encontrar um livro pelo ID, devolvemos um 404 limpo, sem o texto gigante de erro
        return ResponseEntity.notFound().build();
    }

    // 2. Tratamento para o Erro 400 (Má formatação ou falta de dados no JSON)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity tratarError400(MethodArgumentNotValidException ex) {

        // Apanhamos a lista de todos os campos do JSON que falharam nas validações (ex: @NotBlank)
        var erros = ex.getFieldErrors();

        // Convertemos essa lista complexa numa lista simples apenas com o nome do campo e a mensagem
        return ResponseEntity.badRequest().body(erros.stream().map(DadosErroValidacao::new).toList());
    }

    // DTO interno apenas para devolver a mensagem de erro de forma organizada
    private record DadosErroValidacao(String campo, String mensagem) {

        public DadosErroValidacao(FieldError erro) {
            this(erro.getField(), erro.getDefaultMessage());
        }
    }

}
