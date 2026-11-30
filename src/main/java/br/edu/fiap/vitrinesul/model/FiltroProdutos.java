package br.edu.fiap.vitrinesul.model;

import java.math.BigDecimal;

public record FiltroProdutos(String categoria, BigDecimal precoMaximo, int pagina, int tamanho) {
}
