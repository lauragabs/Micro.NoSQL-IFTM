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

import com.laura.mongodb.relacionamentos.relacionamentos.models.Perfil;
import com.laura.mongodb.relacionamentos.relacionamentos.repository.PerfilRepository;

@RestController
@RequestMapping("/perfis")
public class PerfilController {
    @Autowired
    private PerfilRepository perfilRepository;

    @PostMapping
    public Perfil create(@RequestBody Perfil perfil) {
        return perfilRepository.save(perfil);
    }

    @GetMapping
    public List<Perfil> getAll() {
        return perfilRepository.findAll();
    }

    @GetMapping("/{id}")
    public Perfil getById(@PathVariable String id) {
        return perfilRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Perfil update(@PathVariable String id, @RequestBody Perfil perfil) {
        Perfil existente = perfilRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setBio(perfil.getBio());
        existente.setAvatarUrl(perfil.getAvatarUrl());
        return perfilRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        perfilRepository.deleteById(id);
    }
}
