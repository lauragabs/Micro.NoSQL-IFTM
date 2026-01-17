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

import com.laura.mongodb.relacionamentos.relacionamentos.models.Perfil;
import com.laura.mongodb.relacionamentos.relacionamentos.models.Usuario;
import org.springframework.web.bind.annotation.PathVariable;
import com.laura.mongodb.relacionamentos.relacionamentos.repository.PerfilRepository;
import com.laura.mongodb.relacionamentos.relacionamentos.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRespository;

    @Autowired
    private PerfilRepository perfilRepository;

    @GetMapping
    public List<Usuario> getAll(){
        return usuarioRespository.findAll();
    }

    @PostMapping
    public Usuario create(@RequestBody Usuario usuario){
        if (usuario.getPerfil() != null && usuario.getPerfil().getId() == null){
            Perfil perfilSalvo = perfilRepository.save(usuario.getPerfil());
            usuario.setPerfil(perfilSalvo);
        }
        return usuarioRespository.save(usuario);
    }

    @GetMapping("/{id}")
    public Usuario getById(@PathVariable String id) {
        return usuarioRespository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Usuario update(@PathVariable String id, @RequestBody Usuario usuario) {
        Usuario existente = usuarioRespository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNome(usuario.getNome());
        if (usuario.getPerfil() != null) {
            if (usuario.getPerfil().getId() == null) {
                Perfil perfilSalvo = perfilRepository.save(usuario.getPerfil());
                existente.setPerfil(perfilSalvo);
            } else {
                existente.setPerfil(usuario.getPerfil());
            }
        } else {
            existente.setPerfil(null);
        }
        existente.setPostagens(usuario.getPostagens());
        return usuarioRespository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        usuarioRespository.deleteById(id);
    }

}
