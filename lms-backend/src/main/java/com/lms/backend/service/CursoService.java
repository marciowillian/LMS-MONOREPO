package com.lms.backend.service;

import com.lms.backend.dto.CursoDTO;
import com.lms.backend.entity.Curso;
import com.lms.backend.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CursoService {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    public List<CursoDTO> findAll() {
        return cursoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Optional<CursoDTO> findById(Long id) {
        return cursoRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    public Optional<CursoDTO> findByNome(String nome) {
        return cursoRepository.findByNome(nome)
                .map(this::convertToDTO);
    }
    
    public CursoDTO save(CursoDTO cursoDTO) {
        // Verificar se nome já existe
        if (cursoRepository.existsByNome(cursoDTO.getNome())) {
            throw new IllegalArgumentException("Nome do curso já existe");
        }
        
        Curso curso = convertToEntity(cursoDTO);
        Curso savedCurso = cursoRepository.save(curso);
        return convertToDTO(savedCurso);
    }
    
    public CursoDTO update(Long id, CursoDTO cursoDTO) {
        Optional<Curso> existingCurso = cursoRepository.findById(id);
        if (existingCurso.isEmpty()) {
            throw new IllegalArgumentException("Curso não encontrado");
        }
        
        // Verificar se nome já existe (exceto para o próprio curso)
        Optional<Curso> cursoComNome = cursoRepository.findByNome(cursoDTO.getNome());
        if (cursoComNome.isPresent() && !cursoComNome.get().getId().equals(id)) {
            throw new IllegalArgumentException("Nome do curso já existe");
        }
        
        Curso curso = existingCurso.get();
        curso.setNome(cursoDTO.getNome());
        curso.setDescricao(cursoDTO.getDescricao());
        curso.setDataInicio(cursoDTO.getDataInicio());
        // Data fim é recalculada automaticamente no setter da entidade
        
        Curso updatedCurso = cursoRepository.save(curso);
        return convertToDTO(updatedCurso);
    }
    
    public void deleteById(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new IllegalArgumentException("Curso não encontrado");
        }
        cursoRepository.deleteById(id);
    }
    
    private CursoDTO convertToDTO(Curso curso) {
        CursoDTO dto = new CursoDTO();
        dto.setId(curso.getId());
        dto.setNome(curso.getNome());
        dto.setDescricao(curso.getDescricao());
        dto.setDataInicio(curso.getDataInicio());
        dto.setDataFim(curso.getDataFim());
        return dto;
    }
    
    private Curso convertToEntity(CursoDTO dto) {
        Curso curso = new Curso();
        curso.setId(dto.getId());
        curso.setNome(dto.getNome());
        curso.setDescricao(dto.getDescricao());
        curso.setDataInicio(dto.getDataInicio());
        // Data fim é calculada automaticamente no construtor/setter da entidade
        return curso;
    }
}

