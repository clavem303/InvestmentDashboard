package tech.clavem303.repositorios;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import tech.clavem303.modelos.Produto;

import java.util.Optional;

@ApplicationScoped
public class RepositorioDeProduto implements PanacheRepository<Produto> {

    public Optional<Produto> buscaPorTipo(String tipo) {
        return find("tipo", tipo).firstResultOptional();
    }
}
