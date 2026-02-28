package com.openmessagery.ms_messager.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.openmessagery.ms_messager.domain.model.User;
import com.openmessagery.ms_messager.domain.repository.UserRepository;

@Configuration
public class DatabaseUserTeste {

    @Bean
    public CommandLineRunner testDatabase(UserRepository userRepository) {
        return args -> {
            System.out.println("---Iniciando Teste---");

            User novoUsuario = User.builder().username("ronaldocavalcante").email("ronaldocezar2002@gmail.com").password("senha123").enabled(true).build();
            User usuarioSalvo = userRepository.save(novoUsuario);

            System.out.println("--- ✅ Usuário salvo com sucesso! ID: " + usuarioSalvo.getId());
            System.out.println("--- 📅 Criado em: " + usuarioSalvo.getCreatedAt());
        };
    }
    
}
