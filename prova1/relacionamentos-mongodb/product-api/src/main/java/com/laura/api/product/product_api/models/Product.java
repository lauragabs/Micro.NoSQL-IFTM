package com.laura.api.product.product_api.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "product")
public class Product {

    @Id
    private String id;

    @Field("product-identifier")
    private String productIdentifier; // CORRIGIDO: era "produtcIdentifier"

    @Field("nome")
    private String nome;

    @Field("preco")
    private Double preco;

    @Field("descriao")
    private String descricao;

    @Field("categoria")
    private Category category;

}