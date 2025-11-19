package tech.clavem303.modelos;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Produto extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    private String nome;
    private String tipo;
    private BigDecimal rentabilidade;
    private String risco;

    public Produto() {
    }

    public Produto(String nome, BigDecimal rentabilidade, String risco, String tipo) {
        this.nome = nome;
        this.rentabilidade = rentabilidade;
        this.risco = risco;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getRentabilidade() {
        return rentabilidade;
    }

    public String getRisco() {
        return risco;
    }

    public String getTipo() {
        return tipo;
    }
}
