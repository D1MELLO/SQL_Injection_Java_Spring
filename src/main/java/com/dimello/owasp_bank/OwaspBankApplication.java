package com.dimello.owasp_bank;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OwaspBankApplication {

    public static void main(String[] args) {
        SpringApplication.run(OwaspBankApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(UserRepository repository) {
        return (args) -> {
            // Criando um admin para a gente tentar hackear
            repository.save(new User(null, "admin", "senha_super_dificil_123"));
        };
    }
}
