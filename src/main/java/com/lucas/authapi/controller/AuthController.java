package com.lucas.authapi.controller;

import com.lucas.authapi.dto.ApiResponse;
import com.lucas.authapi.model.User;
import com.lucas.authapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody User user) {
        service.register(user);
        return ResponseEntity.ok(
                new ApiResponse("success", "Usuário cadastrado com sucesso!"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody User user) {
        Optional<User> existing = service.login(user.getEmail(), user.getPassword());

        if (existing.isPresent()) {
            return ResponseEntity.ok(new ApiResponse("success", "Login realizado com sucesso!"));
        }

        return ResponseEntity.badRequest()
                .body(new ApiResponse("error", "Credenciais inválidas!"));
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable Long id, @RequestBody User user) {

        Optional<User> updated = service.updateUser(id, user);

        if (updated.isPresent()) {
            return ResponseEntity.ok(
                    new ApiResponse("success", "Usuário atualizado com sucesso!")
            );
        }

        return ResponseEntity.badRequest()
                .body(new ApiResponse("error", "Usuário não encontrado."));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id) {

        if (service.existsById(id)) {
            service.deleteUser(id);
            return ResponseEntity.ok(
                    new ApiResponse("success", "Usuário deletado com sucesso!")
            );
        }

        return ResponseEntity.badRequest()
                .body(new ApiResponse("error", "Usuário não encontrado."));
    }
}
