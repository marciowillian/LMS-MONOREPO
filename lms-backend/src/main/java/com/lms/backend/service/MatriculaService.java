package com.lms.backend.service;

import com.lms.backend.dto.MatriculaDTO;
import com.lms.backend.entity.Curso;
import com.lms.backend.entity.Estudante;
import com.lms.backend.entity.Matricula;
import com.lms.backend.repository.CursoRepository;
import com.lms.backend.repository.EstudanteRepository;
import com.lms.backend.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MatriculaService {
    
    @Autowired
    private MatriculaRepository matriculaRepository;
    
    @Autowired
    private EstudanteRepository estudanteRepository;
    
    @Autowired
    private CursoRepository cursoRepository;
    
    public List<MatriculaDTO> findAll() {
        return matriculaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Optional<MatriculaDTO> findById(Long id) {
        return matriculaRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    public List<MatriculaDTO> findByEstudanteId(Long estudanteId) {
        return matriculaRepository.findByEstudanteId(estudanteId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MatriculaDTO> findByCursoId(Long cursoId) {
        return matriculaRepository.findByCursoId(cursoId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public MatriculaDTO save(MatriculaDTO matriculaDTO) {
        // Verificar se estudante existe
        Optional<Estudante> estudante = estudanteRepository.findById(matriculaDTO.getEstudanteId());
        if (estudante.isEmpty()) {
            throw new IllegalArgumentException("Estudante não encontrado");
        }
        
        // Verificar se curso existe
        Optional<Curso> curso = cursoRepository.findById(matriculaDTO.getCursoId());
        if (curso.isEmpty()) {
            throw new IllegalArgumentException("Curso não encontrado");
        }
        
        // Verificar se estudante já está matriculado no curso
        if (matriculaRepository.existsByEstudanteIdAndCursoId(matriculaDTO.getEstudanteId(), matriculaDTO.getCursoId())) {
            throw new IllegalArgumentException("Estudante já está matriculado neste curso");
        }
        
        // Verificar se estudante não excede o limite de 3 cursos
        long numeroMatriculas = matriculaRepository.countByEstudanteId(matriculaDTO.getEstudanteId());
        if (numeroMatriculas >= 3) {
            throw new IllegalArgumentException("Estudante não pode se matricular em mais de 3 cursos simultaneamente");
        }
        
        Matricula matricula = new Matricula();
        matricula.setEstudante(estudante.get());
        matricula.setCurso(curso.get());
        matricula.setDataMatricula(matriculaDTO.getDataMatricula());
        
        Matricula savedMatricula = matriculaRepository.save(matricula);
        return convertToDTO(savedMatricula);
    }
    
    public void deleteById(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new IllegalArgumentException("Matrícula não encontrada");
        }
        matriculaRepository.deleteById(id);
    }
    
    private MatriculaDTO convertToDTO(Matricula matricula) {
        MatriculaDTO dto = new MatriculaDTO();
        dto.setId(matricula.getId());
        dto.setEstudanteId(matricula.getEstudante().getId());
        dto.setEstudanteNome(matricula.getEstudante().getPrimeiroNome() + " " + matricula.getEstudante().getUltimoNome());
        dto.setCursoId(matricula.getCurso().getId());
        dto.setCursoNome(matricula.getCurso().getNome());
        dto.setDataMatricula(matricula.getDataMatricula());
        return dto;
    }
}

