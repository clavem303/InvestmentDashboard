package tech.clavem303.transferencia;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.Instant;

public record HistoricoDeSimulacao(
        Long id,
        Long clienteId,
        @JsonProperty("produto")
        String nomeDoProduto,
        BigDecimal valorInvestido,
        BigDecimal valorFinal,
        Integer prazoMeses,
        Instant dataSimulacao
) {
}
