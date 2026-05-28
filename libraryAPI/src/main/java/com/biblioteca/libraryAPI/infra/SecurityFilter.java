package com.biblioteca.libraryAPI.infra;

import com.biblioteca.libraryAPI.repository.UsuarioRepository;
import com.biblioteca.libraryAPI.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.antlr.v4.runtime.Token;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Avisa o Spring que isso é um componente genérico gerenciado por ele
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 1. Pega o Token do cabeçalho da requisição
        var tokenJWT = recuperarToken(request);

        // --- O NOSSO RADAR ---
        System.out.println("RADAR 1 - Token recebido do Insomnia: " + tokenJWT);

        if (tokenJWT != null){

            // 2. Extrai o email de dentro do token
            var subject = tokenService.getSubject(tokenJWT);

            System.out.println("RADAR 2 - Utilizador decodificado: " + subject);

            // 3. Busca o usuário no banco de dados para confirmar que ele existe
            var usuario = usuarioRepository.findByLogin(subject);

            // 4. Cria o crachá oficial do Spring Security avisando que ele está autenticado
            var authentication = new UsernamePasswordAuthenticationToken(usuario, null,usuario.getAuthorities());

            // 5. Força a autenticação no contexto atual da API
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        // 6. Manda a requisição seguir o fluxo normal dela (ir para o Controller)
        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var autorizationHeader = request.getHeader("Authorization");

        if(autorizationHeader != null){
            // O padrão da internet é enviar o token com a palavra "Bearer " na frente. Nós tiramos ela aqui.
            return autorizationHeader.replace("Bearer ", "");
        }
        return null;
    }
}
