package com.biblioteca.libraryAPI.repository;

import com.biblioteca.libraryAPI.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor,Integer> {
}
