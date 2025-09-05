package com.lms.backend.service;

import com.lms.backend.dto.TarefaDTO;
import com.lms.backend.entity.CategoriaTarefa;
import com.lms.backend.entity.Curso;
import com.lms.backend.entity.Estudante;
import com.lms.backend.entity.Tarefa;
import com.lms.backend.repository.CategoriaTarefaRepository;
import com.lms.backend.repository.CursoRepository;
import com.lms.backend.repository.EstudanteRepository;
import com.lms.backend.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TarefaService {
    
    @Autowired
    private TarefaRepository tarefaRepository;
    
    @Autowired
    private EstudanteRepository estudanteRepository;
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private CategoriaTarefaRepository categoriaTarefaRepository;
    
    public List<TarefaDTO> findAll() {
        return tarefaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Optional<TarefaDTO> findById(Long id) {
        return tarefaRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    public List<TarefaDTO> findByEstudanteId(Long estudanteId) {
        return tarefaRepository.findByEstudanteId(estudanteId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TarefaDTO> findByCursoId(Long cursoId) {
        return tarefaRepository.findByCursoId(cursoId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TarefaDTO> findByEstudanteIdAndCursoId(Long estudanteId, Long cursoId) {
        return tarefaRepository.findByEstudanteIdAndCursoId(estudanteId, cursoId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TarefaDTO> findByEstudanteIdAndData(Long estudanteId, LocalDate data) {
        return tarefaRepository.findByEstudanteIdAndData(estudanteId, data).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public TarefaDTO save(TarefaDTO tarefaDTO) {
        // Verificar se estudante existe
        Optional<Estudante> estudante = estudanteRepository.findById(tarefaDTO.getEstudanteId());
        if (estudante.isEmpty()) {
            throw new IllegalArgumentException("Estudante não encontrado");
        }
        
        // Verificar se curso existe
        Optional<Curso> curso = cursoRepository.findById(tarefaDTO.getCursoId());
        if (curso.isEmpty()) {
            throw new IllegalArgumentException("Curso não encontrado");
        }
        
        // Verificar se categoria existe
        Optional<CategoriaTarefa> categoria = categoriaTarefaRepository.findById(tarefaDTO.getCategoriaId());
        if (categoria.isEmpty()) {
            throw new IllegalArgumentException("Categoria não encontrada");
        }
        
        Tarefa tarefa = new Tarefa();
        tarefa.setData(tarefaDTO.getData());
        tarefa.setCategoria(categoria.get());
        tarefa.setDescricao(tarefaDTO.getDescricao());
        tarefa.setTempoGasto(tarefaDTO.getTempoGasto());
        tarefa.setEstudante(estudante.get());
        tarefa.setCurso(curso.get());
        
        Tarefa savedTarefa = tarefaRepository.save(tarefa);
        return convertToDTO(savedTarefa);
    }
    
    public TarefaDTO update(Long id, TarefaDTO tarefaDTO) {
        Optional<Tarefa> existingTarefa = tarefaRepository.findById(id);
        if (existingTarefa.isEmpty()) {
            throw new IllegalArgumentException("Tarefa não encontrada");
        }
        
        // Verificar se categoria existe
        Optional<CategoriaTarefa> categoria = categoriaTarefaRepository.findById(tarefaDTO.getCategoriaId());
        if (categoria.isEmpty()) {
            throw new IllegalArgumentException("Categoria não encontrada");
        }
        
        Tarefa tarefa = existingTarefa.get();
        tarefa.setData(tarefaDTO.getData());
        tarefa.setCategoria(categoria.get());
        tarefa.setDescricao(tarefaDTO.getDescricao());
        tarefa.setTempoGasto(tarefaDTO.getTempoGasto());
        
        Tarefa updatedTarefa = tarefaRepository.save(tarefa);
        return convertToDTO(updatedTarefa);
    }
    
    public void deleteById(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new IllegalArgumentException("Tarefa não encontrada");
        }
        tarefaRepository.deleteById(id);
    }
    
    private TarefaDTO convertToDTO(Tarefa tarefa) {
        TarefaDTO dto = new TarefaDTO();
        dto.setId(tarefa.getId());
        dto.setData(tarefa.getData());
        dto.setCategoriaId(tarefa.getCategoria().getId());
        dto.setCategoriaNome(tarefa.getCategoria().getNome());
        dto.setDescricao(tarefa.getDescricao());
        dto.setTempoGasto(tarefa.getTempoGasto());
        dto.setEstudanteId(tarefa.getEstudante().getId());
        dto.setCursoId(tarefa.getCurso().getId());
        dto.setCursoNome(tarefa.getCurso().getNome());
        return dto;
    }
}

