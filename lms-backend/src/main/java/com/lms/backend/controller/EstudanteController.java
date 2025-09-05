package com.lms.backend.controller;

import com.lms.backend.dto.EstudanteDTO;
import com.lms.backend.service.EstudanteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/estudantes")
@CrossOrigin(origins = "*")
public class EstudanteController {
    
    @Autowired
    private EstudanteService estudanteService;
    
    @GetMapping
    public ResponseEntity<List<EstudanteDTO>> getAllEstudantes() {
        List<EstudanteDTO> estudantes = estudanteService.findAll();
        return ResponseEntity.ok(estudantes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EstudanteDTO> getEstudanteById(@PathVariable Long id) {
        Optional<EstudanteDTO> estudante = estudanteService.findById(id);
        return estudante.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<EstudanteDTO> getEstudanteByEmail(@PathVariable String email) {
        Optional<EstudanteDTO> estudante = estudanteService.findByEmail(email);
        return estudante.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<?> createEstudante(@Valid @RequestBody EstudanteDTO estudanteDTO) {
        try {
            EstudanteDTO savedEstudante = estudanteService.save(estudanteDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedEstudante);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEstudante(@PathVariable Long id, @Valid @RequestBody EstudanteDTO estudanteDTO) {
        try {
            EstudanteDTO updatedEstudante = estudanteService.update(id, estudanteDTO);
            return ResponseEntity.ok(updatedEstudante);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEstudante(@PathVariable Long id) {
        try {
            estudanteService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/{id}/matriculas/count")
    public ResponseEntity<Long> countMatriculasByEstudante(@PathVariable Long id) {
        long count = estudanteService.countMatriculasByEstudanteId(id);
        return ResponseEntity.ok(count);
    }
}

