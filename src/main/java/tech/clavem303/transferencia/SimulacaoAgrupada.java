package tech.clavem303.transferencia;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SimulacaoAgrupada(
        @JsonProperty("produto")
        String nomeDoProduto,
        LocalDate data,
        @JsonProperty("quantidadeSimulacoes")
        Long quantidadeSimulacoes,
        @JsonProperty("mediaValorFinal")
        BigDecimal mediaValorFinal
) {
    public SimulacaoAgrupada(String nomeDoProduto, LocalDate data, Long quantidadeSimulacoes, Double mediaDouble) {
        this(
                nomeDoProduto,
                data,
                quantidadeSimulacoes,
                BigDecimal.valueOf(mediaDouble).setScale(2, java.math.RoundingMode.HALF_UP)
        );
    }
}
