package com.laura.mongodb.relacionamentos.relacionamentos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.laura.mongodb.relacionamentos.relacionamentos.models.Perfil;

public interface PerfilRepository extends MongoRepository<Perfil, String> {

}
