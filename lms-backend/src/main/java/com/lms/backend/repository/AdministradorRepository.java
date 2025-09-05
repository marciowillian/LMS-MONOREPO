package com.lms.backend.repository;

import com.lms.backend.entity.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {
    
    Optional<Administrador> findByNomeDeUsuario(String nomeDeUsuario);
    
    boolean existsByNomeDeUsuario(String nomeDeUsuario);
}

