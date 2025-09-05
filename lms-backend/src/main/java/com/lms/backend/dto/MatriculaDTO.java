package com.lms.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaDTO {
    
    private Long id;
    
    @NotNull(message = "Estudante é obrigatório")
    private Long estudanteId;
    
    private String estudanteNome;
    
    @NotNull(message = "Curso é obrigatório")
    private Long cursoId;
    
    private String cursoNome;
    
    @NotNull(message = "Data de matrícula é obrigatória")
    private LocalDate dataMatricula;
    
    public MatriculaDTO(Long estudanteId, Long cursoId, LocalDate dataMatricula) {
        this.estudanteId = estudanteId;
        this.cursoId = cursoId;
        this.dataMatricula = dataMatricula;
    }
}

