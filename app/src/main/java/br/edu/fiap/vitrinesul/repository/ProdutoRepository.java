package br.edu.fiap.vitrinesul.repository;

import br.edu.fiap.vitrinesul.dto.ProdutoResumo;
import br.edu.fiap.vitrinesul.model.FiltroProdutos;
import br.edu.fiap.vitrinesul.model.Produto;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public Optional<ProdutoResumo> buscarPorSku(String sku){
        return find("sku", sku)
                .project(ProdutoResumo.class)
                .firstResultOptional();
    }

    public List<ProdutoResumo> buscarDisponiveis(String categoria) {
        return consultarDisponiveis(categoria, Sort.by("sku")).list();
    }

    public Optional<ProdutoResumo> buscarMenorPrecoDisponivel(String categoria) {
        // O SKU define a ordem quando dois produtos têm o mesmo preço.
        return consultarDisponiveis(categoria, Sort.by("preco").and("sku")).firstResultOptional();
    }

    private PanacheQuery<ProdutoResumo> consultarDisponiveis(String categoria, Sort ordem) {
        return find("categoria = :categoria and estoque > 0", ordem, Map.of("categoria", categoria))
                .project(ProdutoResumo.class);
    }

    public List<ProdutoResumo> buscar(FiltroProdutos filtro) {
        List<String> condicoes = new ArrayList<>();
        Map<String, Object> parametros = new HashMap<>();

        if (filtro.categoria() != null) {
            condicoes.add("categoria = :categoria");
            parametros.put("categoria", filtro.categoria());
        }

        if (filtro.precoMaximo() != null) {
            condicoes.add("preco <= :precoMaximo");
            parametros.put("precoMaximo", filtro.precoMaximo());
        }

        Sort ordem = Sort.by("sku");

        PanacheQuery<Produto> consulta = condicoes.isEmpty()
                ? findAll(ordem)
                : find(String.join(" and ", condicoes), ordem, parametros);


        return consulta.project(ProdutoResumo.class)
                .page(Page.of(filtro.pagina(), filtro.tamanho()))
                .list();
    }
}
