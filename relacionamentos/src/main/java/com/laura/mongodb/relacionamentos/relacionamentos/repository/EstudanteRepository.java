package com.laura.mongodb.relacionamentos.relacionamentos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.laura.mongodb.relacionamentos.relacionamentos.models.Estudante;

public interface EstudanteRepository extends MongoRepository<Estudante, String> {
}
