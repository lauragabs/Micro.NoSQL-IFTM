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

import com.laura.mongodb.relacionamentos.relacionamentos.models.Curso;
import com.laura.mongodb.relacionamentos.relacionamentos.repository.CursoRepository;

@RestController
@RequestMapping("/cursos")
public class CursoController {
    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    public Curso create(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }

    @GetMapping
    public List<Curso> getAll() {
        return cursoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Curso getById(@PathVariable String id) {
        return cursoRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Curso update(@PathVariable String id, @RequestBody Curso curso) {
        Curso existente = cursoRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNome(curso.getNome());
        existente.setEstudantes(curso.getEstudantes());
        return cursoRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        cursoRepository.deleteById(id);
    }
}
