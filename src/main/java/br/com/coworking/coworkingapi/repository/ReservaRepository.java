package br.com.coworking.coworkingapi.repository;

import br.com.coworking.coworkingapi.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    @Query("""
    SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END
    FROM Reserva r
    WHERE r.espaco.id = :espacoId
    AND (:inicio < r.fim AND :fim > r.inicio)
""")
    boolean existeConflito(Long espacoId, LocalDateTime inicio, LocalDateTime fim);
}