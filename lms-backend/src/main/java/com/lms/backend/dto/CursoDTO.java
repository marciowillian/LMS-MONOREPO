package com.lms.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoDTO {
    
    private Long id;
    
    @NotBlank(message = "Nome do curso é obrigatório")
    private String nome;
    
    private String descricao;
    
    @NotNull(message = "Data de início é obrigatória")
    private LocalDate dataInicio;
    
    private LocalDate dataFim;
    
    public CursoDTO(String nome, String descricao, LocalDate dataInicio) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        // Data fim é calculada como 6 meses após a data de início
        if (dataInicio != null) {
            this.dataFim = dataInicio.plusMonths(6);
        }
    }
   
    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
        // Recalcula a data fim quando a data de início é alterada
        if (dataInicio != null) {
            this.dataFim = dataInicio.plusMonths(6);
        }
    }
}

