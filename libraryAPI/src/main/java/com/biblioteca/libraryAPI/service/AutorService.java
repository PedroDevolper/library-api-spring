package com.biblioteca.libraryAPI.service;

import com.biblioteca.libraryAPI.dto.AutorRecord;
import com.biblioteca.libraryAPI.dto.AutorResponse;
import com.biblioteca.libraryAPI.entity.Autor;
import com.biblioteca.libraryAPI.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public Page<AutorResponse> listarAutores(Pageable pageable) {
        return autorRepository.findAll(pageable).map(AutorResponse::new);
    }

    public AutorResponse salvarAutor(AutorRecord autorRecord){

        Autor novoAutor = new Autor();

        novoAutor.setNome(autorRecord.nome());
        novoAutor.setNacionalidade(autorRecord.nacionalidade());

        Autor autorSalvo = autorRepository.save(novoAutor);


        return new AutorResponse(autorSalvo);

    }

    public AutorResponse atualizarAutor(Integer idAutor, AutorRecord autorRecord){

        Autor autorAtualizado = autorRepository.findById(idAutor).orElse(null);

        if(autorAtualizado != null){

            autorAtualizado.setNome(autorRecord.nome());
            autorAtualizado.setNacionalidade(autorRecord.nacionalidade());

            autorRepository.save(autorAtualizado);

            return new AutorResponse(autorAtualizado);
        }

        return null;
    }

    public void deletarAutor(Integer idAutor){
        autorRepository.deleteById(idAutor);
    }
}
