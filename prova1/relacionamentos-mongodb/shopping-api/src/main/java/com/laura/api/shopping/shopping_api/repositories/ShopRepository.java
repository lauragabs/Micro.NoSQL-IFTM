package com.laura.api.shopping.shopping_api.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.laura.api.shopping.shopping_api.models.Shop;

public interface ShopRepository extends MongoRepository<Shop, String> {

    List<Shop> findByUserIdentifier(String userIdentifier);

    List<Shop> findByDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("{ 'itens.productIdentifier': ?0 }")
    List<Shop> findByProductIdentifier(String productIdentifier);
}
