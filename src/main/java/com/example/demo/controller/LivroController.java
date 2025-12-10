package com.example.demo.controller;

import com.example.demo.model.Livro;
import com.example.demo.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    @Autowired
    private LivroRepository livroRepository;

    // 1. Criar (POST)
    @PostMapping
    public ResponseEntity<Object> criarLivro(@RequestBody Livro livro) {
        if (livro.getTitulo() == null || livro.getAutor() == null) {
            return ResponseEntity.badRequest().body("Título e Autor são obrigatórios.");
        }
        return ResponseEntity.status(201).body(livroRepository.save(livro));
    }

    // 2. Ler Todos (GET)
    @GetMapping
    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    // 3. Ler por ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable Long id) {
        return livroRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Atualizar (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizarLivro(@PathVariable Long id, @RequestBody Livro dados) {
        return livroRepository.findById(id).map(livro -> {
            livro.setTitulo(dados.getTitulo());
            livro.setAutor(dados.getAutor());
            livro.setIsbn(dados.getIsbn());
            livro.setAnoPublicacao(dados.getAnoPublicacao());
            livro.setDisponivel(dados.getDisponivel());
            return ResponseEntity.ok((Object) livroRepository.save(livro));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 5. Excluir (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirLivro(@PathVariable Long id) {
        if (livroRepository.existsById(id)) {
            livroRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}