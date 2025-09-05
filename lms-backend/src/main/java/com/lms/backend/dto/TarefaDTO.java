package com.lms.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarefaDTO {
    
    private Long id;
    
    @NotNull(message = "Data é obrigatória")
    private LocalDate data;
    
    @NotNull(message = "Categoria é obrigatória")
    private Long categoriaId;
    
    private String categoriaNome;
    
    private String descricao;
    
    @NotNull(message = "Tempo gasto é obrigatório")
    private LocalTime tempoGasto;
    
    @NotNull(message = "Estudante é obrigatório")
    private Long estudanteId;
    
    @NotNull(message = "Curso é obrigatório")
    private Long cursoId;
    
    private String cursoNome;

}

