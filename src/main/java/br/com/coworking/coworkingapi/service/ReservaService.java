package br.com.coworking.coworkingapi.service;

import br.com.coworking.coworkingapi.dto.ReservaCreateDTO;
import br.com.coworking.coworkingapi.dto.ReservaResumoDTO;
import br.com.coworking.coworkingapi.entity.Reserva;
import br.com.coworking.coworkingapi.entity.Usuario;
import br.com.coworking.coworkingapi.repository.ReservaRepository;
import br.com.coworking.coworkingapi.repository.UsuarioRepository;
import br.com.coworking.coworkingapi.repository.EspacoRepository;
import br.com.coworking.coworkingapi.security.UsuarioLogado;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;
    private final EspacoRepository espacoRepository;

    public ReservaService(ReservaRepository reservaRepository,
                          UsuarioRepository usuarioRepository,
                          EspacoRepository espacoRepository) {
        this.reservaRepository = reservaRepository;
        this.usuarioRepository = usuarioRepository;
        this.espacoRepository = espacoRepository;
    }

    // CREATE (USANDO JWT)
    public Reserva criar(ReservaCreateDTO dto) {

        if (reservaRepository.existeConflito(dto.getEspacoId(), dto.getInicio(), dto.getFim())) {
            throw new RuntimeException("Já existe reserva nesse horário para este espaço.");
        }

        String email = UsuarioLogado.getEmail();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Reserva reserva = new Reserva();
        reserva.setUsuario(usuario);
        reserva.setEspaco(
                espacoRepository.findById(dto.getEspacoId())
                        .orElseThrow(() ->
                                new RuntimeException("Espaço não encontrado.")
                        )
        );        reserva.setInicio(dto.getInicio());
        reserva.setFim(dto.getFim());

        return reservaRepository.save(reserva);
    }

    // LISTAR
    public List<Reserva> listar() {
        return reservaRepository.findAll();
    }

    // RESUMO
    public ReservaResumoDTO gerarResumo() {

        List<Reserva> reservas = reservaRepository.findAll();

        long total = reservas.size();

        Map<String, Long> porTipo = reservas.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getEspaco().getTipo(),
                        Collectors.counting()
                ));

        double mediaHoras = reservas.stream()
                .mapToDouble(r ->
                        Duration.between(r.getInicio(), r.getFim()).toHours()
                )
                .average()
                .orElse(0.0);

        BigDecimal receita = reservas.stream()
                .map(r -> {
                    long horas = Duration.between(r.getInicio(), r.getFim()).toHours();
                    return r.getEspaco().getValorHora()
                            .multiply(BigDecimal.valueOf(horas));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new ReservaResumoDTO(
                total,
                porTipo,
                mediaHoras,
                receita
        );
    }
}