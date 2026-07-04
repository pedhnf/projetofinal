package br.com.coworking.coworkingapi.service;

import br.com.coworking.coworkingapi.dto.LoginDTO;
import br.com.coworking.coworkingapi.dto.LoginResponseDTO;
import br.com.coworking.coworkingapi.dto.UsuarioCreateDTO;
import br.com.coworking.coworkingapi.dto.UsuarioResponseDTO;
import br.com.coworking.coworkingapi.entity.Endereco;
import br.com.coworking.coworkingapi.entity.Role;
import br.com.coworking.coworkingapi.entity.Usuario;
import br.com.coworking.coworkingapi.repository.UsuarioRepository;
import br.com.coworking.coworkingapi.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final JwtService jwtService;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository,
                          JwtService jwtService,
                          PasswordEncoder encoder) {
        this.repository = repository;
        this.jwtService = jwtService;
        this.encoder = encoder;
    }

    public UsuarioResponseDTO criar(UsuarioCreateDTO dto) {

        Endereco endereco = new Endereco();
        endereco.setRua(dto.getEndereco().getRua());
        endereco.setNumero(dto.getEndereco().getNumero());
        endereco.setBairro(dto.getEndereco().getBairro());
        endereco.setCidade(dto.getEndereco().getCidade());
        endereco.setEstado(dto.getEndereco().getEstado());
        endereco.setCep(dto.getEndereco().getCep());

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(encoder.encode(dto.getSenha()));
        usuario.setTelefone(dto.getTelefone());
        usuario.setRole(Role.USER);
        usuario.setEndereco(endereco);

        Usuario salvo = repository.save(usuario);

        return new UsuarioResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail(),
                salvo.getTelefone(),
                salvo.getEndereco()
        );
    }

    public List<UsuarioResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(usuario -> new UsuarioResponseDTO(
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getEmail(),
                        usuario.getTelefone(),
                        usuario.getEndereco()
                ))
                .toList();
    }

    public LoginResponseDTO login(LoginDTO dto) {

        Usuario usuario = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!encoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        String token = jwtService.gerarToken(
                usuario.getEmail(),
                usuario.getRole().name()
        );

        UsuarioResponseDTO usuarioDTO = new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTelefone(),
                usuario.getEndereco()
        );

        return new LoginResponseDTO(token, usuarioDTO);
    }
}