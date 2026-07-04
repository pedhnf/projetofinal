package br.com.coworking.coworkingapi.repository;

import br.com.coworking.coworkingapi.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}