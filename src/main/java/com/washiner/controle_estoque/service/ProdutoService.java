package com.washiner.controle_estoque.service;

import com.washiner.controle_estoque.model.ProdutoModel;
import com.washiner.controle_estoque.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoModel salvarService(ProdutoModel produto) {
        return produtoRepository.save(produto);
    }

    public List<ProdutoModel> listarService() {
        return produtoRepository.findAll();
    }

    public ProdutoModel buscarId(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("id nao encontrado"));
    }

    public void deleteService(Long id) {
        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id nao encontrado"));
        produtoRepository.delete(produto);
    }

    public ProdutoModel atualizarService(Long id, ProdutoModel novoProduto) {
        ProdutoModel produtoBanco = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id nao encontrado"));
        produtoBanco.setNome(novoProduto.getNome());
        produtoBanco.setDescricao(novoProduto.getDescricao());
        produtoBanco.setPreco(novoProduto.getPreco());
        produtoBanco.setQuantidadeEstoque(novoProduto.getQuantidadeEstoque());
        produtoBanco.setUnidade(novoProduto.getUnidade());
        produtoBanco.setStatus(novoProduto.getStatus());
        return produtoRepository.save(produtoBanco);

    }
}
