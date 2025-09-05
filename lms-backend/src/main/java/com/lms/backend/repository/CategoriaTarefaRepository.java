package com.lms.backend.repository;

import com.lms.backend.entity.CategoriaTarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaTarefaRepository extends JpaRepository<CategoriaTarefa, Long> {
    
    Optional<CategoriaTarefa> findByNome(String nome);
    
    boolean existsByNome(String nome);
}

