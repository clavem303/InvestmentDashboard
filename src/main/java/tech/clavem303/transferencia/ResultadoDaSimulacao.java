package tech.clavem303.transferencia;

import java.math.BigDecimal;
import java.time.Instant;

public record ResultadoDaSimulacao(
        BigDecimal valorFinal,
        BigDecimal rentabilidadeEfetiva,
        Integer prazoMeses,
        Instant dataSimulacao
) {
}
