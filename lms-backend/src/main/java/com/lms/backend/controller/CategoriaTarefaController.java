package com.lms.backend.controller;

import com.lms.backend.entity.CategoriaTarefa;
import com.lms.backend.service.CategoriaTarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaTarefaController {
    
    @Autowired
    private CategoriaTarefaService categoriaTarefaService;
    
    @GetMapping
    public ResponseEntity<List<CategoriaTarefa>> getAllCategorias() {
        List<CategoriaTarefa> categorias = categoriaTarefaService.findAll();
        return ResponseEntity.ok(categorias);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaTarefa> getCategoriaById(@PathVariable Long id) {
        Optional<CategoriaTarefa> categoria = categoriaTarefaService.findById(id);
        return categoria.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/nome/{nome}")
    public ResponseEntity<CategoriaTarefa> getCategoriaByNome(@PathVariable String nome) {
        Optional<CategoriaTarefa> categoria = categoriaTarefaService.findByNome(nome);
        return categoria.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
}

