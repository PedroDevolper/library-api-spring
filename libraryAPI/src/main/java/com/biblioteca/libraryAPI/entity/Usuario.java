package com.biblioteca.libraryAPI.entity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_usuarios")
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String login;

    private String password;


    // Essa anotação avisa o banco para salvar a palavra (STRING) em vez do número (0 ou 1) do Enum
    @Enumerated(EnumType.STRING)
    private UserRole role;

    // --- MÉTODOS OBRIGATÓRIOS DO USERDETAILS ---

    // 1. O Spring pergunta: "Quais são os poderes desse usuário?"
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(this.role == UserRole.ADMIN){
            // Se for Admin, damos o crachá de ADMIN e também o de USER (ele pode tudo)
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"));
        }
        // Se não for Admin, damos apenas o crachá básico de USER
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    // 2. O Spring pergunta: "Qual é a senha?" (O Lombok já gerou o getPassword(), então não precisamos sobrescrever aqui)

    // 3. O Spring pergunta: "Qual é o nome de usuário (login)?"

    @Override
    public String getUsername() {
        return  this.login; // Apontamos para a nossa variável 'login'
    }


    // 4. As 4 perguntas de bloqueio de conta. Como não vamos usar bloqueio agora, retornamos 'true' para todas.
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
