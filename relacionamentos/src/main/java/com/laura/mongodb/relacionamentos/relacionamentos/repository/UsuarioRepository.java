package com.laura.mongodb.relacionamentos.relacionamentos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.laura.mongodb.relacionamentos.relacionamentos.models.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

}
