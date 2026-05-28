package com.biblioteca.libraryAPI.service;


import com.biblioteca.libraryAPI.dto.LivroRecord;
import com.biblioteca.libraryAPI.dto.LivroResponse;
import com.biblioteca.libraryAPI.entity.Autor;
import com.biblioteca.libraryAPI.entity.Livro;
import com.biblioteca.libraryAPI.repository.AutorRepository;
import com.biblioteca.libraryAPI.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;


    public Page<LivroResponse> listarLivros(Pageable pageable) {
        return livroRepository.findAll(pageable).map(LivroResponse::new);
    }

    public LivroResponse salvarLivro (LivroRecord livro){

        Autor autor = autorRepository.findById(livro.autorId()).orElse(null); //Verificando se o autor existe para poder criar o novo livro

        if(autor != null){

            Livro novoLivro = new Livro();

            novoLivro.setAutor(autor);
            novoLivro.setTitulo(livro.titulo());
            novoLivro.setAnoPublicacao(livro.anoPublicacao());


            Livro livroSalvo = livroRepository.save(novoLivro);
            return new LivroResponse(livroSalvo);
        }
        return null;
    }

    public void deletarLivro (Integer id){

        // 1. Vai à base de dados de verdade e procura o livro.
        // 2. Se não encontrar (orElseThrow), NÓS lançamos propositadamente a exceção exata
        // que o nosso paramédico está treinado para apanhar!

        var livro = livroRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        livroRepository.delete(livro);
    }
}
