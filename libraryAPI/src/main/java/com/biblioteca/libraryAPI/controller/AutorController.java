package com.biblioteca.libraryAPI.controller;


import com.biblioteca.libraryAPI.dto.AutorRecord;
import com.biblioteca.libraryAPI.dto.AutorResponse;
import com.biblioteca.libraryAPI.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/autores")
public class AutorController {


    @Autowired
    private AutorService service;


    @GetMapping
    public Page<AutorResponse> listar (@PageableDefault(size = 10, sort = {"nome"}) Pageable page){
        return service.listarAutores(page);
    }

    @PutMapping("/{id}")
    public AutorResponse atualizar(@PathVariable Integer id, @RequestBody @Valid AutorRecord autor){
        return service.atualizarAutor(id, autor);
    }

    @PostMapping
    public AutorResponse salvar(@RequestBody @Valid AutorRecord autor){
        return service.salvarAutor(autor);
    }

    @DeleteMapping("/{id}")
    public void deletarAutor (@PathVariable Integer id){
        service.deletarAutor(id);
    }
}
