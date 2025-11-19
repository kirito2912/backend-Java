package com.portalvotos.controller;

import com.portalvotos.dto.ApiResponse;
import com.portalvotos.dto.LoginRequest;
import com.portalvotos.model.Usuario;
import com.portalvotos.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;

    public AuthController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest req) {
        // placeholder: en real verificar hashed password
        Usuario u = usuarioRepository.findByUsername(req.getUsername()).orElse(null);
        if (u == null) return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Usuario no encontrado", null));
        if (!u.getPassword().equals(req.getPassword())) return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Credenciales inválidas", null));
        return ResponseEntity.ok(new ApiResponse<>(true, "OK", "token-simulado"));
    }

    @PostMapping("/registro")
    public ResponseEntity<ApiResponse<Usuario>> registro(@RequestBody Usuario u) {
        Usuario saved = usuarioRepository.save(u);
        return ResponseEntity.ok(new ApiResponse<>(true, "Usuario creado", saved));
    }
}
