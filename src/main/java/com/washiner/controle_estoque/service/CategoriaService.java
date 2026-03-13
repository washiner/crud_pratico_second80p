package com.washiner.controle_estoque.service;

import com.washiner.controle_estoque.model.CategoriaModel;
import com.washiner.controle_estoque.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaModel salvarService(CategoriaModel categoria) {
        return categoriaRepository.save(categoria);
    }
    public List<CategoriaModel> listaTodosService() {
        return categoriaRepository.findAll();
    }
    public CategoriaModel buscarPorIdService(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id nao encontrado"));
    }
    public void deleteService(Long id) {
        CategoriaModel categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id nao encontrado"));
        categoriaRepository.delete(categoria);
    }
    public CategoriaModel atualizarService(Long id, CategoriaModel novaCategoria) {
        CategoriaModel categoriaBanco = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id nao encontrado"));
        categoriaBanco.setNome(novaCategoria.getNome());
        categoriaBanco.setDescricao(novaCategoria.getDescricao());
        categoriaBanco.setStatus(novaCategoria.getStatus());
        return categoriaRepository.save(categoriaBanco);
    }
}
