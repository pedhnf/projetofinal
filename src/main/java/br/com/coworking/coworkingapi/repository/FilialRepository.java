package br.com.coworking.coworkingapi.repository;

import br.com.coworking.coworkingapi.entity.Filial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilialRepository extends JpaRepository<Filial, Long> {
}