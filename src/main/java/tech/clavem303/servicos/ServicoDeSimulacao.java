package tech.clavem303.servicos;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import tech.clavem303.transferencia.*;
import tech.clavem303.modelos.Produto;
import tech.clavem303.modelos.Simulacao;
import tech.clavem303.repositorios.RepositorioDeProduto;
import tech.clavem303.repositorios.RepositorioDeSimulacao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ServicoDeSimulacao {

    @Inject
    RepositorioDeProduto repositorioDeProduto;

    @Inject
    RepositorioDeSimulacao repositorioDeSimulacao;

    @Transactional
    public RespostaDaSimulacao simular(RequisicaoDaSimulacao requisicao) {

        Produto produto = repositorioDeProduto.buscaPorTipo(requisicao.tipoProduto())
                .orElseThrow(() -> new NotFoundException(
                        "Produto do tipo " + requisicao.tipoProduto() + " não encontrado.")
                );

        BigDecimal valorFinal = calcularValorTotal(produto, requisicao);

        Simulacao novaSimulacao = popularSimulacao(produto, requisicao, valorFinal);

        repositorioDeSimulacao.persist(novaSimulacao);

       return construirResposta(produto, novaSimulacao);
    }

    @Transactional
    public List<HistoricoDeSimulacao> buscarTodasSimulacoes() {

        return repositorioDeSimulacao.listAll()
                .stream()
                //.filter(Objects::nonNull)
                .map(this::converterEntidadeParaHistorico)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<SimulacaoAgrupada> buscarRelatorioDiario() {
        return repositorioDeSimulacao.agruparPorProdutoEDia();
    }

    private HistoricoDeSimulacao converterEntidadeParaHistorico(Simulacao entidade) {
        return new HistoricoDeSimulacao(
                entidade.getId(),
                entidade.getClienteId(),
                entidade.getNomeDoProduto(),
                entidade.getValorInvestido(),
                entidade.getValorFinal(),
                entidade.getPrazoMeses(),
                entidade.getDataSimulacao()
        );
    }

    private RespostaDaSimulacao construirResposta(Produto produto, Simulacao simulacao) {

        ProdutoValidado produtoValidado = new ProdutoValidado(
                produto.getId(),
                produto.getNome(),
                produto.getTipo(),
                produto.getRentabilidade(),
                produto.getRisco()
        );

        ResultadoDaSimulacao resultadoDaSimulacao = new ResultadoDaSimulacao(
                simulacao.getValorFinal(),
                produto.getRentabilidade(),
                simulacao.getPrazoMeses(),
                simulacao.getDataSimulacao()
        );

        return new RespostaDaSimulacao(produtoValidado, resultadoDaSimulacao);
    }

    private BigDecimal calcularValorTotal(Produto produto, RequisicaoDaSimulacao requisicao) {
        BigDecimal valorInvestido = requisicao.valor();
        BigDecimal taxaAnual = produto.getRentabilidade();

        double taxaDouble = taxaAnual.doubleValue();
        double periodosDouble = requisicao.prazoMeses() / 12.0;
        double multiplicador = Math.pow(1.0 + taxaDouble, periodosDouble);

        BigDecimal multiplicadorBD = BigDecimal.valueOf(multiplicador);
        BigDecimal valorFinal = valorInvestido.multiply(multiplicadorBD);
        return valorFinal.setScale(2, RoundingMode.HALF_UP);
    }

    private Simulacao popularSimulacao(Produto produto, RequisicaoDaSimulacao requisicao, BigDecimal valorFinal) {
        return new Simulacao(
                requisicao.clienteId(),
                Instant.now().truncatedTo(ChronoUnit.SECONDS),
                produto.getNome(),
                requisicao.prazoMeses(),
                valorFinal,
                requisicao.valor()
        );
    }
}
