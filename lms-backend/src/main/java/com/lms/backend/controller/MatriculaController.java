package com.lms.backend.controller;

import com.lms.backend.dto.MatriculaDTO;
import com.lms.backend.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(origins = "*")
public class MatriculaController {
    
    @Autowired
    private MatriculaService matriculaService;
    
    @GetMapping
    public ResponseEntity<List<MatriculaDTO>> getAllMatriculas() {
        List<MatriculaDTO> matriculas = matriculaService.findAll();
        return ResponseEntity.ok(matriculas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MatriculaDTO> getMatriculaById(@PathVariable Long id) {
        Optional<MatriculaDTO> matricula = matriculaService.findById(id);
        return matricula.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/estudante/{estudanteId}")
    public ResponseEntity<List<MatriculaDTO>> getMatriculasByEstudante(@PathVariable Long estudanteId) {
        List<MatriculaDTO> matriculas = matriculaService.findByEstudanteId(estudanteId);
        return ResponseEntity.ok(matriculas);
    }
    
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<MatriculaDTO>> getMatriculasByCurso(@PathVariable Long cursoId) {
        List<MatriculaDTO> matriculas = matriculaService.findByCursoId(cursoId);
        return ResponseEntity.ok(matriculas);
    }
    
    @PostMapping
    public ResponseEntity<?> createMatricula(@Valid @RequestBody MatriculaDTO matriculaDTO) {
        try {
            MatriculaDTO savedMatricula = matriculaService.save(matriculaDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedMatricula);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMatricula(@PathVariable Long id) {
        try {
            matriculaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

