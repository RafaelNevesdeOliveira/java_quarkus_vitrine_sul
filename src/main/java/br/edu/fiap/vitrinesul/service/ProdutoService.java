package br.edu.fiap.vitrinesul.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import br.edu.fiap.vitrinesul.dto.ProdutoResumo;
import br.edu.fiap.vitrinesul.model.FiltroProdutos;
import br.edu.fiap.vitrinesul.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProdutoService {

    private final ProdutoRepository repository;


    @Inject
    public ProdutoService(ProdutoRepository repository) {

        this.repository = repository;
    }

    public Optional<ProdutoResumo> buscarPorSku(String sku) {

        return repository.buscarPorSku(sku);
    }


    public List<ProdutoResumo> buscarDisponiveis(String categoria) {
        return repository.buscarDisponiveis(padronizarCategoria(categoria));
    }

    public Optional<ProdutoResumo> buscarMenorPrecoDisponivel(String categoria) {
        return repository.buscarMenorPrecoDisponivel(padronizarCategoria(categoria));
    }

    public List<ProdutoResumo> buscar(String categoria, String precoMaximo, String pagina, String tamanho) {
        String categoriaNormalizada = categoria == null || categoria.isBlank()
                ? null : padronizarCategoria(categoria);
        BigDecimal preco = precoOpcional(precoMaximo);
        int indice = inteiro(pagina, "pagina");
        int limite = inteiro(tamanho, "tamanho");

        if (indice < 0 || limite < 1 || limite > 20) {
            throw new FiltroInvalidoException("pagina deve ser ≥ 0 e tamanho deve estar entre 1 e 20.");
        }
        if ((long) indice * limite > Integer.MAX_VALUE) {
            throw new FiltroInvalidoException("O deslocamento da página ultrapassa o limite aceito.");
        }
        return repository.buscar(new FiltroProdutos(categoriaNormalizada, preco, indice, limite));
    }


    private static String padronizarCategoria(String categoria) {
        return categoria.strip().toUpperCase(Locale.ROOT);
    }

    private static BigDecimal precoOpcional(String valor) {
        if (valor == null) {
            return null;
        }

        BigDecimal preco;
        try {
            preco = new BigDecimal(valor);
        } catch (NumberFormatException e) {
            throw new FiltroInvalidoException("precoMaximo deve ser decimal, por exemplo 129.90.");
        }
        if (preco.signum() < 0 || preco.scale() > 2 || preco.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new FiltroInvalidoException("precoMaximo deve ser positivo ou zero, com até duas casas decimais.");
        }
        return preco;
    }

    private static int inteiro(String valor, String parametro) {

        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new FiltroInvalidoException(parametro + " deve ser um número inteiro.");
        }
    }
}
