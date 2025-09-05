package com.lms.backend.service;

import com.lms.backend.entity.CategoriaTarefa;
import com.lms.backend.repository.CategoriaTarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaTarefaService {
    
    @Autowired
    private CategoriaTarefaRepository categoriaTarefaRepository;
    
    public List<CategoriaTarefa> findAll() {
        return categoriaTarefaRepository.findAll();
    }
    
    public Optional<CategoriaTarefa> findById(Long id) {
        return categoriaTarefaRepository.findById(id);
    }
    
    public Optional<CategoriaTarefa> findByNome(String nome) {
        return categoriaTarefaRepository.findByNome(nome);
    }
}

