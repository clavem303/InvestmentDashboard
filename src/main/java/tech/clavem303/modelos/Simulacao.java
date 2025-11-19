package tech.clavem303.modelos;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class Simulacao extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clienteId;
    private String nomeDoProduto;
    private BigDecimal valorInvestido;
    private BigDecimal valorFinal;
    private Integer prazoMeses;
    private Instant dataSimulacao;

    public Simulacao() {
    }

    public Simulacao(Long clienteId, Instant dataSimulacao, String nomeDoProduto, Integer prazoMeses, BigDecimal valorFinal, BigDecimal valorInvestido) {
        this.clienteId = clienteId;
        this.dataSimulacao = dataSimulacao;
        this.nomeDoProduto = nomeDoProduto;
        this.prazoMeses = prazoMeses;
        this.valorFinal = valorFinal;
        this.valorInvestido = valorInvestido;
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public Instant getDataSimulacao() {
        return dataSimulacao;
    }

    public String getNomeDoProduto() {
        return nomeDoProduto;
    }

    public Integer getPrazoMeses() {
        return prazoMeses;
    }

    public BigDecimal getValorInvestido() {
        return valorInvestido;
    }

    public BigDecimal getValorFinal() {
        return valorFinal;
    }
}
