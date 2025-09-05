package com.lms.backend.repository;

import com.lms.backend.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
    List<Tarefa> findByEstudanteId(Long estudanteId);
    
    List<Tarefa> findByCursoId(Long cursoId);
    
    List<Tarefa> findByEstudanteIdAndCursoId(Long estudanteId, Long cursoId);
    
    List<Tarefa> findByEstudanteIdAndData(Long estudanteId, LocalDate data);
    
    @Query("SELECT t FROM Tarefa t WHERE t.estudante.id = :estudanteId AND t.data BETWEEN :dataInicio AND :dataFim")
    List<Tarefa> findByEstudanteIdAndDataBetween(@Param("estudanteId") Long estudanteId, 
                                                 @Param("dataInicio") LocalDate dataInicio, 
                                                 @Param("dataFim") LocalDate dataFim);
}

