package com.lms.backend.controller;

import com.lms.backend.dto.TarefaDTO;
import com.lms.backend.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {
    
    @Autowired
    private TarefaService tarefaService;
    
    @GetMapping
    public ResponseEntity<List<TarefaDTO>> getAllTarefas() {
        List<TarefaDTO> tarefas = tarefaService.findAll();
        return ResponseEntity.ok(tarefas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TarefaDTO> getTarefaById(@PathVariable Long id) {
        Optional<TarefaDTO> tarefa = tarefaService.findById(id);
        return tarefa.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/estudante/{estudanteId}")
    public ResponseEntity<List<TarefaDTO>> getTarefasByEstudante(@PathVariable Long estudanteId) {
        List<TarefaDTO> tarefas = tarefaService.findByEstudanteId(estudanteId);
        return ResponseEntity.ok(tarefas);
    }
    
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<TarefaDTO>> getTarefasByCurso(@PathVariable Long cursoId) {
        List<TarefaDTO> tarefas = tarefaService.findByCursoId(cursoId);
        return ResponseEntity.ok(tarefas);
    }
    
    @GetMapping("/estudante/{estudanteId}/curso/{cursoId}")
    public ResponseEntity<List<TarefaDTO>> getTarefasByEstudanteAndCurso(
            @PathVariable Long estudanteId, 
            @PathVariable Long cursoId) {
        List<TarefaDTO> tarefas = tarefaService.findByEstudanteIdAndCursoId(estudanteId, cursoId);
        return ResponseEntity.ok(tarefas);
    }
    
    @GetMapping("/estudante/{estudanteId}/data/{data}")
    public ResponseEntity<List<TarefaDTO>> getTarefasByEstudanteAndData(
            @PathVariable Long estudanteId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        List<TarefaDTO> tarefas = tarefaService.findByEstudanteIdAndData(estudanteId, data);
        return ResponseEntity.ok(tarefas);
    }
    
    @PostMapping
    public ResponseEntity<?> createTarefa(@Valid @RequestBody TarefaDTO tarefaDTO) {
        try {
            TarefaDTO savedTarefa = tarefaService.save(tarefaDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedTarefa);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTarefa(@PathVariable Long id, @Valid @RequestBody TarefaDTO tarefaDTO) {
        try {
            TarefaDTO updatedTarefa = tarefaService.update(id, tarefaDTO);
            return ResponseEntity.ok(updatedTarefa);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTarefa(@PathVariable Long id) {
        try {
            tarefaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

