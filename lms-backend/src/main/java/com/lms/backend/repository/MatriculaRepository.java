package com.lms.backend.repository;

import com.lms.backend.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    
    List<Matricula> findByEstudanteId(Long estudanteId);
    
    List<Matricula> findByCursoId(Long cursoId);
    
    Optional<Matricula> findByEstudanteIdAndCursoId(Long estudanteId, Long cursoId);
    
    boolean existsByEstudanteIdAndCursoId(Long estudanteId, Long cursoId);
    
    @Query("SELECT COUNT(m) FROM Matricula m WHERE m.estudante.id = :estudanteId")
    long countByEstudanteId(@Param("estudanteId") Long estudanteId);
}

