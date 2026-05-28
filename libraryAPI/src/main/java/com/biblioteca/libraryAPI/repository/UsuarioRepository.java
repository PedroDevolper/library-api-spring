package com.biblioteca.libraryAPI.repository;

import com.biblioteca.libraryAPI.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // O Spring Security vai usar esse metodo para buscar o usuário pelo login na hora da autenticação.
    // Repare que ele retorna um 'UserDetails' (o contrato), e não um 'Usuario' direto!

    UserDetails findByLogin(String login);
}
