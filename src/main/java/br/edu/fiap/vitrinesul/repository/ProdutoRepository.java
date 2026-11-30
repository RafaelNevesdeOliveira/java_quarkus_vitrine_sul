package br.edu.fiap.vitrinesul.repository;

import br.edu.fiap.vitrinesul.dto.ProdutoResumo;
import br.edu.fiap.vitrinesul.model.Produto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public Optional<ProdutoResumo> buscarPorSku(String sku){
        return find("sku", sku)
                .project(ProdutoResumo.class)
                .firstResultOptional();
    }
}
