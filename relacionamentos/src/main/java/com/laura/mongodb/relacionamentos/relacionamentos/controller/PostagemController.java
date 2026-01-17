package com.laura.mongodb.relacionamentos.relacionamentos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import com.laura.mongodb.relacionamentos.relacionamentos.models.Postagem;
import com.laura.mongodb.relacionamentos.relacionamentos.repository.PostagemRepository;

@RestController
@RequestMapping("/postagens")
public class PostagemController {
    @Autowired
    private PostagemRepository postagemRepository;

    @PostMapping
    public Postagem create(@RequestBody Postagem postagem) {
        return postagemRepository.save(postagem);
    }

    @GetMapping
    public List<Postagem> getAll() {
        return postagemRepository.findAll();
    }

    @GetMapping("/{id}")
    public Postagem getById(@PathVariable String id) {
        return postagemRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Postagem update(@PathVariable String id, @RequestBody Postagem postagem) {
        Postagem existente = postagemRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setTitulo(postagem.getTitulo());
        existente.setConteudo(postagem.getConteudo());
        return postagemRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        postagemRepository.deleteById(id);
    }
}
