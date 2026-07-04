package br.com.coworking.coworkingapi.dto;

import java.math.BigDecimal;
import java.util.Map;

public class ReservaResumoDTO {

    private Long totalReservas;
    private Map<String, Long> reservasPorTipoEspaco;
    private Double duracaoMediaHoras;
    private BigDecimal receitaTotal;

    public ReservaResumoDTO() {
    }

    public ReservaResumoDTO(Long totalReservas,
                            Map<String, Long> reservasPorTipoEspaco,
                            Double duracaoMediaHoras,
                            BigDecimal receitaTotal) {
        this.totalReservas = totalReservas;
        this.reservasPorTipoEspaco = reservasPorTipoEspaco;
        this.duracaoMediaHoras = duracaoMediaHoras;
        this.receitaTotal = receitaTotal;
    }

    public Long getTotalReservas() {
        return totalReservas;
    }

    public Map<String, Long> getReservasPorTipoEspaco() {
        return reservasPorTipoEspaco;
    }

    public Double getDuracaoMediaHoras() {
        return duracaoMediaHoras;
    }

    public BigDecimal getReceitaTotal() {
        return receitaTotal;
    }
}