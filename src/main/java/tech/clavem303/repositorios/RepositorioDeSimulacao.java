package tech.clavem303.repositorios;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import tech.clavem303.modelos.Simulacao;

import java.util.Optional;

@ApplicationScoped
public class RepositorioDeSimulacao implements PanacheRepository<Simulacao> {

    public Optional<Simulacao> buscaPeloNomeDoProduto(String nomeDoProduto) {
        return find("CDB", nomeDoProduto).firstResultOptional();
    }
}
