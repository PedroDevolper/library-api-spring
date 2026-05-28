package com.biblioteca.libraryAPI.controller;

import com.biblioteca.libraryAPI.dto.DadosAutenticacao;
import com.biblioteca.libraryAPI.dto.DadosTokenJWT;
import com.biblioteca.libraryAPI.entity.Usuario;
import com.biblioteca.libraryAPI.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService; // Injetamos a nossa fábrica de tokens

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {

        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());

        // O Leão de Chácara valida a senha
        var authentication = manager.authenticate(authenticationToken);

        // Se chegou nesta linha, a senha está correta!
        // Pegamos o usuário autenticado (o Principal) e mandamos gerar o Token
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        // Devolvemos o 200 OK, mas agora entregando o Token empacotado no nosso DTO!
        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }
}