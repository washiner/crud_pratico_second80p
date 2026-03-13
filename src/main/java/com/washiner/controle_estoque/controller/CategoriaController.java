package com.washiner.controle_estoque.controller;

import com.washiner.controle_estoque.model.CategoriaModel;
import com.washiner.controle_estoque.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaModel> salvar(@RequestBody CategoriaModel categoria){
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.salvarService(categoria));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaModel>> listar(){
        return ResponseEntity.ok(categoriaService.listaTodosService());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaModel> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(categoriaService.buscarPorIdService(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
       categoriaService.deleteService(id);
       return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaModel> atualizar(@PathVariable Long id, @RequestBody CategoriaModel novoCategoria){
        return ResponseEntity.ok(categoriaService.atualizarService(id, novoCategoria));
    }


}




