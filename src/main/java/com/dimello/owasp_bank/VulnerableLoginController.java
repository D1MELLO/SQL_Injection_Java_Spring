package com.dimello.owasp_bank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import java.sql.*;

@RestController
@RequestMapping("/api/v1/auth")
public class VulnerableLoginController {

    @Autowired
    private DataSource dataSource;

    @PostMapping("/login")
    public String login(@RequestBody User login) {
        // AQUI ESTÁ A FALHA DE SQL INJECTION
        String sql = "SELECT * FROM users WHERE username = '" + login.getUsername() +
                "' AND password = '" + login.getPassword() + "'";

        try (Connection c = dataSource.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            if (rs.next()) {
                return "LOGIN SUCESSO! Bem-vindo " + rs.getString("username");
            } else {
                return "FALHA NO LOGIN";
            }
        } catch (SQLException e) {
            return "Erro: " + e.getMessage();
        }
    }
}