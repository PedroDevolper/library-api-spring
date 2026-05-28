package com.biblioteca.libraryAPI.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.biblioteca.libraryAPI.entity.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    // O Spring vai puxar aquela senha que colocamos no application.properties
    @Value("${api.security.token.secret}")
    private String secret;

    public String gerarToken(Usuario usuario) {
        try {
            var algoritmo = Algorithm.HMAC256(secret); // Define o algoritmo de criptografia
            return JWT.create()
                    .withIssuer("API Biblioteca") // Quem está emitindo o crachá
                    .withSubject(usuario.getLogin()) // De quem é o crachá (o email do usuário)
                    .withExpiresAt(dataExpiracao()) // Quando o crachá vence
                    .sign(algoritmo); // Assina e finaliza
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token jwt", exception);
        }
    }

    private Instant dataExpiracao() {
        // Define que a pulseira VIP dura exatamente 2 horas a partir do momento do login
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

    public String getSubject(String tokenJWT) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.require(algoritmo)
                    .withIssuer("API Biblioteca")
                    .build()
                    .verify(tokenJWT)// Verifica se a assinatura é válida e não expirou
                    .getSubject(); // Pega o email (login) de dentro do token
        }catch (Exception exception){
            throw new RuntimeException("Token JWT inválido ou expirado!", exception);
        }
    }
}