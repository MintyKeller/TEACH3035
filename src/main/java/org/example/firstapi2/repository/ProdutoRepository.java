package org.example.firstapi2.repository;

import org.example.firstapi2.model.Produto;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProdutoRepository {
    private final List<Produto> produtos = new ArrayList<>();
    private long proximoId = 1;

    public List<Produto> listar() {
        return produtos;
    }

    public Produto salvar(Produto produto) {
        produto.setId(proximoId++);
        produtos.add(produto);
        return produto;
    }

    public Optional<Produto> buscarPorId(Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public boolean remover(Long id) {
        return produtos.removeIf(p -> p.getId().equals(id));
    }
}
