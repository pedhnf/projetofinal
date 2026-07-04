package br.com.coworking.coworkingapi.controller;

import br.com.coworking.coworkingapi.dto.LoginDTO;
import br.com.coworking.coworkingapi.dto.LoginResponseDTO;
import br.com.coworking.coworkingapi.dto.UsuarioCreateDTO;
import br.com.coworking.coworkingapi.dto.UsuarioResponseDTO;
import br.com.coworking.coworkingapi.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final UsuarioService usuarioService;

    public AuthenticationController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginDTO dto) {
        return usuarioService.login(dto);
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponseDTO> registrar(@RequestBody UsuarioCreateDTO dto) {

        UsuarioResponseDTO usuario = usuarioService.criar(dto);

        return ResponseEntity.ok(usuario);
    }
}