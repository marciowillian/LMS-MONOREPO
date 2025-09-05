package com.lms.backend.repository;

import com.lms.backend.entity.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstudanteRepository extends JpaRepository<Estudante, Long> {
    
    Optional<Estudante> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    @Query("SELECT COUNT(m) FROM Matricula m WHERE m.estudante.id = :estudanteId")
    long countMatriculasByEstudanteId(@Param("estudanteId") Long estudanteId);
}

