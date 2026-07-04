package br.com.coworking.coworkingapi.controller;

import br.com.coworking.coworkingapi.dto.UsuarioCreateDTO;
import br.com.coworking.coworkingapi.dto.UsuarioResponseDTO;
import br.com.coworking.coworkingapi.dto.LoginDTO;
import br.com.coworking.coworkingapi.service.UsuarioService;
import br.com.coworking.coworkingapi.dto.LoginResponseDTO;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return service.listar();
    }
}