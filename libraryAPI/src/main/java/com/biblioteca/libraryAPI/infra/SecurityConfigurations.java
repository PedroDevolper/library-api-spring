package com.biblioteca.libraryAPI.infra;


import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Avisa o Spring que essa é uma classe de configuração
@EnableWebSecurity // Diz para o Spring que nós vamos personalizar as regras de segurança
public class SecurityConfigurations {

    @Autowired
    private SecurityFilter securityFilter;

    @Bean // O @Bean serve para exportar essa configuração para que o Spring a carregue
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http.csrf(csrf -> csrf.disable()) // Desabilita proteção contra ataques que não afetam APIs REST com Token
                .sessionManagement(sm-> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Define que a API é Stateless (sem guardar sessão)
                .authorizeHttpRequests(req -> {

                    // Aqui definimos quem entra e quem fica de fora!

                    // Liberamos o POST na rota de login para qualquer um tentar entrar
                    req.requestMatchers(HttpMethod.POST, "/login").permitAll();

                    // NOVA LINHA: Liberamos a rota interna de erros do Spring!
                    req.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll();

                    req.requestMatchers(HttpMethod.DELETE, "/livros/*").hasAnyRole("ADMIN");

                    // Qualquer outra rota do sistema, precisa estar autenticado
                    req.anyRequest().authenticated();
                })
                // 2. A linha mágica: colocamos o nosso segurança antes do padrão do Spring
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Avisamos o Spring que usaremos o algoritmo BCrypt
    }

}
