package com.dimello.owasp_bank;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // O Spring cria a busca segura automaticamente aqui

    // A Mágica do Spring: Apenas declarando isso, ele cria a query segura.
    // SQL gerado: SELECT * FROM users WHERE username = ?
    Optional<User> findByUsername(String username);
}