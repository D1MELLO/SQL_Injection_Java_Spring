package com.dimello.owasp_bank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/v2/auth")
public class SecureLoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public String login(@RequestBody User login) {
        // 1. Busca o usuário pelo nome usando o método seguro que acabamos de criar
        Optional<User> userOpt = userRepository.findByUsername(login.getUsername());

        // 2. Verifica se o usuário existe (isPresent) E se a senha bate
        if (userOpt.isPresent()) {
            User dbUser = userOpt.get();
            if (dbUser.getPassword().equals(login.getPassword())) {
                return "✅ LOGIN SEGURO SUCESSO! (Protegido por JPA/Hibernate)";
            }
        }

        return "🛡️ FALHA NO LOGIN (Tentativa Bloqueada)";
    }
}