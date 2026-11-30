package br.edu.fiap.vitrinesul.dto;

import java.math.BigDecimal;

public record ProdutoResumo(String sku, String nome, String categoria, BigDecimal preco) {
}
