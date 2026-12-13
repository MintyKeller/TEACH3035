package org.example.firstapi2.controller;

import org.example.firstapi2.dto.ProdutoRequest;
import org.example.firstapi2.dto.ProdutoResponse;
import org.example.firstapi2.model.Produto;
import org.example.firstapi2.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<ProdutoResponse> listar() {
        return this.produtoService.listar();
    }

    @PostMapping
    public ProdutoResponse salvar(@RequestBody ProdutoRequest dados) {
        return this.produtoService.salvar(dados);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse>buscarPorId(@PathVariable Long id) {
        return ResponseEntity.of(produtoService.buscarPorId(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerPorId(@PathVariable Long id) {
        if (this.produtoService.remover(id)) {
            return ResponseEntity.noContent().build(); // 204: removeu
        } else {
            return ResponseEntity.notFound().build();  // 404: não existe
        }
    }
    @PatchMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizar(@PathVariable Long id, @RequestBody ProdutoRequest dados) {
        return ResponseEntity.of(produtoService.atualizar(id, dados));
    }
}