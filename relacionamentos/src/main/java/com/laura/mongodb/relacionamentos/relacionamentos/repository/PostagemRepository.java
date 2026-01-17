package com.laura.mongodb.relacionamentos.relacionamentos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.laura.mongodb.relacionamentos.relacionamentos.models.Postagem;

public interface PostagemRepository extends MongoRepository<Postagem, String> {
}
