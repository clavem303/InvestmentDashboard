package tech.clavem303.transferencia;

import java.math.BigDecimal;

public record ProdutoValidado(
        Long id,
        String nome,
        String tipo,
        BigDecimal rentabilidade,
        String risco
) {
}
