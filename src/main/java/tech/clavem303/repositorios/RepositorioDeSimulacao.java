package tech.clavem303.repositorios;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import tech.clavem303.modelos.Simulacao;
import tech.clavem303.transferencia.SimulacaoAgrupada;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class RepositorioDeSimulacao implements PanacheRepository<Simulacao> {

    public Optional<Simulacao> buscaPeloNomeDoProduto(String nomeDoProduto) {
        return find("nomeDoProduto", nomeDoProduto).firstResultOptional();
    }

    @SuppressWarnings("unchecked")
    public List<SimulacaoAgrupada> agruparPorProdutoEDia() {

        String hql = """
                    SELECT new tech.clavem303.transferencia.SimulacaoAgrupada(
                        s.nomeDoProduto,
                        CAST(s.dataSimulacao AS LocalDate),
                        COUNT(s),
                        AVG(s.valorFinal)
                    )
                    FROM Simulacao s
                    GROUP BY s.nomeDoProduto, CAST(s.dataSimulacao AS LocalDate)
                """;

        return (List<SimulacaoAgrupada>) getEntityManager()
                .createQuery(hql)
                .getResultList();
    }

}
