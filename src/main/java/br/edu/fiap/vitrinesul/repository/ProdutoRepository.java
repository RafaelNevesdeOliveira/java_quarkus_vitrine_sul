package br.edu.fiap.vitrinesul.repository;

import br.edu.fiap.vitrinesul.dto.ProdutoResumo;
import br.edu.fiap.vitrinesul.model.FiltroProdutos;
import br.edu.fiap.vitrinesul.model.Produto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public Optional<ProdutoResumo> buscarPorSku(String sku){
        return find("sku", sku)
                .project(ProdutoResumo.class)
                .firstResultOptional();
    }

//    TODO
//    Buscar a pagina da vitrine com os filtros de categoria e precco maximo
//    @param filtro categoria e preco opccionais, indice e tamanho ja validados
//    @return os resumos da pagina ou uma lista vazia
    public List<ProdutoResumo> buscar(FiltroProdutos filtro){
//
    }
}
