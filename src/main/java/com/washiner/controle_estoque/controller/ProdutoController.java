package com.washiner.controle_estoque.controller;

import com.washiner.controle_estoque.model.ProdutoModel;
import com.washiner.controle_estoque.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ProdutoModel> salvar(@RequestBody ProdutoModel produto){
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoService.salvarService(produto));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> listar(){
        return ResponseEntity.ok(produtoService.listarService());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoModel> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(produtoService.buscarId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        produtoService.deleteService(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoModel> atualizar(@PathVariable Long id, @RequestBody ProdutoModel novoProduto){
        return ResponseEntity.ok(produtoService.atualizarService(id, novoProduto));
    }

}










