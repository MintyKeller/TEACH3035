package org.example.firstapi2.service;

import org.example.firstapi2.dto.ProdutoRequest;
import org.example.firstapi2.dto.ProdutoResponse;
import org.example.firstapi2.model.Produto;
import org.example.firstapi2.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    private ProdutoResponse paraResponse(Produto p) {
        return new ProdutoResponse(p.getId(), p.getNome(), p.getPreco());
    }

    public List<ProdutoResponse> listar() {
        return this.produtoRepository.listar().stream()
                .map(this::paraResponse)
                .toList();
    }


    public ProdutoResponse salvar(ProdutoRequest dados) {
        Produto produto = new Produto();
        produto.setNome(dados.nome());
        produto.setPreco(dados.preco());

        Produto salvo = this.produtoRepository.salvar(produto);
        return new ProdutoResponse(salvo.getId(), salvo.getNome(), salvo.getPreco());
    }

    public Optional<ProdutoResponse> buscarPorId(Long id) {
        return this.produtoRepository.buscarPorId(id).map(this::paraResponse);
    }

    public boolean remover(Long id) {
        return this.produtoRepository.remover(id);
    }
    public Optional<ProdutoResponse> atualizar(Long id, ProdutoRequest dados) {
        Optional<Produto> encontrado = this.produtoRepository.buscarPorId(id);

        if (encontrado.isPresent()) {
            Produto produto = encontrado.get();
            if (dados.nome() != null) {
                produto.setNome(dados.nome());
            }
            if (dados.preco() != null){
                produto.setPreco(dados.preco());
            }
        }
        return encontrado.map(this::paraResponse);
    }
}
