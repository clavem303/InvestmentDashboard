package tech.clavem303.transferencia;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record RequisicaoDaSimulacao(
        @JsonProperty ("clienteId")
        Long clienteId,
        BigDecimal valor,
        Integer prazoMeses,
        String tipoProduto
) {
}
