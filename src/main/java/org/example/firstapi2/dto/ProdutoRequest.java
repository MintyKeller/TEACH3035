package org.example.firstapi2.dto;

import java.math.BigDecimal;

public record ProdutoRequest(String nome, BigDecimal preco) {}