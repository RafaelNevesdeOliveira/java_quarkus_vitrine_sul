package br.edu.fiap.vitrinesul.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 20)
    public String sku;

    @Column(nullable = false, length = 120)
    public String nome;

    @Column(nullable = false, length = 32)
    public String categoria;

    @Column(nullable = false, precision = 12, scale = 2)
    public BigDecimal preco;

    @Column(nullable = false)
    public int estoque;

    @Column(nullable = false, precision = 12, scale = 2)
    public BigDecimal custo;


}
