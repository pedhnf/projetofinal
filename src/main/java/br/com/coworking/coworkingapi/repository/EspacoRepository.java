package br.com.coworking.coworkingapi.repository;

import br.com.coworking.coworkingapi.entity.Espaco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspacoRepository extends JpaRepository<Espaco, Long> {
}