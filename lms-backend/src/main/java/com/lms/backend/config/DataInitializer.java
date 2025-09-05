package com.lms.backend.config;

import com.lms.backend.entity.Administrador;
import com.lms.backend.entity.CategoriaTarefa;
import com.lms.backend.entity.Estudante;
import com.lms.backend.repository.AdministradorRepository;
import com.lms.backend.repository.CategoriaTarefaRepository;
import com.lms.backend.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CategoriaTarefaRepository categoriaTarefaRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @Autowired
    private AdministradorRepository administradorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Inicializar categorias de tarefa se não existirem
        if (categoriaTarefaRepository.count() == 0) {
            categoriaTarefaRepository.save(new CategoriaTarefa("PESQUISA"));
            categoriaTarefaRepository.save(new CategoriaTarefa("PRÁTICA"));
            categoriaTarefaRepository.save(new CategoriaTarefa("ASSISTIR_VIDEOAULA"));
        }

        // Criar um estudante de teste se não existir
        if (estudanteRepository.findByEmail("teste@teste.com").isEmpty()) {
            Estudante estudante = new Estudante();
            estudante.setPrimeiroNome("Teste");
            estudante.setUltimoNome("Teste");
            estudante.setEmail("teste@teste.com");
            estudante.setTelefone("11999999999");
            estudante.setDataNascimento(java.time.LocalDate.of(2000, 1, 1));
            estudante.setSenha(passwordEncoder.encode("password")); // Senha criptografada
            estudanteRepository.save(estudante);
        }

        // Criar um administrador padrão se não existir
        if (administradorRepository.findByNomeDeUsuario("admin").isEmpty()) {
            Administrador admin = new Administrador();
            admin.setNomeDeUsuario("admin");
            admin.setSenha(passwordEncoder.encode("admin123"));
            administradorRepository.save(admin);
        }
    }
}

