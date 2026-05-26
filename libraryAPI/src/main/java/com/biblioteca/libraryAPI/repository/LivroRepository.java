package com.biblioteca.libraryAPI.repository;

import com.biblioteca.libraryAPI.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Integer> {
}
