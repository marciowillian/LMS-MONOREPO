package com.lms.backend.service;

import com.lms.backend.dto.EstudanteDTO;
import com.lms.backend.entity.Estudante;
import com.lms.backend.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstudanteService {
    
    @Autowired
    private EstudanteRepository estudanteRepository;
    
    public List<EstudanteDTO> findAll() {
        return estudanteRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Optional<EstudanteDTO> findById(Long id) {
        return estudanteRepository.findById(id)
                .map(this::convertToDTO);
    }
    
    public Optional<EstudanteDTO> findByEmail(String email) {
        return estudanteRepository.findByEmail(email)
                .map(this::convertToDTO);
    }
    
    public EstudanteDTO save(EstudanteDTO estudanteDTO) {
        // Validar idade mínima de 16 anos
        if (estudanteDTO.getDataNascimento() != null) {
            int idade = Period.between(estudanteDTO.getDataNascimento(), LocalDate.now()).getYears();
            if (idade < 16) {
                throw new IllegalArgumentException("Estudante deve ter no mínimo 16 anos");
            }
        }
        
        // Verificar se email já existe
        if (estudanteRepository.existsByEmail(estudanteDTO.getEmail())) {
            throw new IllegalArgumentException("Email já está em uso");
        }
        
        Estudante estudante = convertToEntity(estudanteDTO);
        Estudante savedEstudante = estudanteRepository.save(estudante);
        return convertToDTO(savedEstudante);
    }
    
    public EstudanteDTO update(Long id, EstudanteDTO estudanteDTO) {
        Optional<Estudante> existingEstudante = estudanteRepository.findById(id);
        if (existingEstudante.isEmpty()) {
            throw new IllegalArgumentException("Estudante não encontrado");
        }
        
        // Validar idade mínima de 16 anos
        if (estudanteDTO.getDataNascimento() != null) {
            int idade = Period.between(estudanteDTO.getDataNascimento(), LocalDate.now()).getYears();
            if (idade < 16) {
                throw new IllegalArgumentException("Estudante deve ter no mínimo 16 anos");
            }
        }
        
        // Verificar se email já existe (exceto para o próprio estudante)
        Optional<Estudante> estudanteComEmail = estudanteRepository.findByEmail(estudanteDTO.getEmail());
        if (estudanteComEmail.isPresent() && !estudanteComEmail.get().getId().equals(id)) {
            throw new IllegalArgumentException("Email já está em uso");
        }
        
        Estudante estudante = existingEstudante.get();
        estudante.setPrimeiroNome(estudanteDTO.getPrimeiroNome());
        estudante.setUltimoNome(estudanteDTO.getUltimoNome());
        estudante.setDataNascimento(estudanteDTO.getDataNascimento());
        estudante.setEmail(estudanteDTO.getEmail());
        estudante.setTelefone(estudanteDTO.getTelefone());
        
        Estudante updatedEstudante = estudanteRepository.save(estudante);
        return convertToDTO(updatedEstudante);
    }
    
    public void deleteById(Long id) {
        if (!estudanteRepository.existsById(id)) {
            throw new IllegalArgumentException("Estudante não encontrado");
        }
        estudanteRepository.deleteById(id);
    }
    
    public long countMatriculasByEstudanteId(Long estudanteId) {
        return estudanteRepository.countMatriculasByEstudanteId(estudanteId);
    }
    
    private EstudanteDTO convertToDTO(Estudante estudante) {
        EstudanteDTO dto = new EstudanteDTO();
        dto.setId(estudante.getId());
        dto.setPrimeiroNome(estudante.getPrimeiroNome());
        dto.setUltimoNome(estudante.getUltimoNome());
        dto.setDataNascimento(estudante.getDataNascimento());
        dto.setEmail(estudante.getEmail());
        dto.setTelefone(estudante.getTelefone());
        return dto;
    }
    
    private Estudante convertToEntity(EstudanteDTO dto) {
        Estudante estudante = new Estudante();
        estudante.setId(dto.getId());
        estudante.setPrimeiroNome(dto.getPrimeiroNome());
        estudante.setUltimoNome(dto.getUltimoNome());
        estudante.setDataNascimento(dto.getDataNascimento());
        estudante.setEmail(dto.getEmail());
        estudante.setTelefone(dto.getTelefone());
        estudante.setSenha(dto.getSenha());
        return estudante;
    }
}

