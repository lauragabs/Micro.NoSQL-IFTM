package com.laura.mongodb.relacionamentos.relacionamentos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.laura.mongodb.relacionamentos.relacionamentos.models.Curso;

public interface CursoRepository extends MongoRepository<Curso, String> {
}
