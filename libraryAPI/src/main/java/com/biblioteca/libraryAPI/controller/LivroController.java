package com.biblioteca.libraryAPI.controller;


import com.biblioteca.libraryAPI.dto.LivroRecord;
import com.biblioteca.libraryAPI.dto.LivroResponse;
import com.biblioteca.libraryAPI.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {


    @Autowired
    private LivroService service;


    @GetMapping
    public Page<LivroResponse> listar(@PageableDefault(size = 10,sort = {"titulo"}) Pageable page){
        return service.listarLivros(page);
    }


    @PostMapping
    public LivroResponse salvar(@RequestBody @Valid LivroRecord livro){
        return service.salvarLivro(livro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity excluir (@PathVariable Integer id){

        service.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

}
