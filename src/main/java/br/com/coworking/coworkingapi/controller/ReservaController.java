package br.com.coworking.coworkingapi.controller;

import br.com.coworking.coworkingapi.dto.ReservaCreateDTO;
import br.com.coworking.coworkingapi.dto.ReservaResumoDTO;
import br.com.coworking.coworkingapi.entity.Reserva;
import br.com.coworking.coworkingapi.service.ReservaService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    //Criar reserva
    @PostMapping
    public ResponseEntity<Reserva> criar(@RequestBody ReservaCreateDTO dto) {
        return ResponseEntity.ok(service.criar(dto));
    }

    //Resumo
    @GetMapping("/resumo")
    public ResponseEntity<ReservaResumoDTO> resumo() {
        return ResponseEntity.ok(service.gerarResumo());
    }

    @GetMapping
    public ResponseEntity<List<Reserva>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}