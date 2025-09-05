package com.lms.backend.config;

import com.lms.backend.entity.Administrador;
import com.lms.backend.entity.Estudante;
import com.lms.backend.repository.AdministradorRepository;
import com.lms.backend.repository.EstudanteRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EstudanteRepository estudanteRepository;
    private final AdministradorRepository administradorRepository;

    public CustomUserDetailsService(EstudanteRepository estudanteRepository, AdministradorRepository administradorRepository) {
        this.estudanteRepository = estudanteRepository;
        this.administradorRepository = administradorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Primeiro tenta encontrar um estudante pelo email
        Optional<Estudante> estudante = estudanteRepository.findByEmail(username);
        if (estudante.isPresent()) {
            return new User(
                estudante.get().getEmail(), 
                estudante.get().getSenha(), 
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
            );
        }

        // Se não encontrou estudante, tenta encontrar um administrador pelo nome de usuário
        Optional<Administrador> administrador = administradorRepository.findByNomeDeUsuario(username);
        if (administrador.isPresent()) {
            return new User(
                administrador.get().getNomeDeUsuario(), 
                administrador.get().getSenha(), 
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );
        }

        throw new UsernameNotFoundException("Usuário não encontrado: " + username);
    }
}


