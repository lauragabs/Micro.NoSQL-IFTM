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

import com.laura.mongodb.relacionamentos.relacionamentos.models.Estudante;
import com.laura.mongodb.relacionamentos.relacionamentos.repository.EstudanteRepository;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {
    @Autowired
    private EstudanteRepository estudanteRepository;

    @PostMapping
    public Estudante create(@RequestBody Estudante estudante) {
        return estudanteRepository.save(estudante);
    }

    @GetMapping
    public List<Estudante> getAll() {
        return estudanteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Estudante getById(@PathVariable String id) {
        return estudanteRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Estudante update(@PathVariable String id, @RequestBody Estudante estudante) {
        Estudante existente = estudanteRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNome(estudante.getNome());
        existente.setCursos(estudante.getCursos());
        return estudanteRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        estudanteRepository.deleteById(id);
    }
}
