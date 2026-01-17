package com.laura.api.product.product_api.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private String id;

    @NotBlank(message = "productIdentifier é obrigatório")
    private String productIdentifier;

    @NotBlank(message = "nome é obrigatório")
    private String nome;

    @NotNull(message = "preco é obrigatório")
    private Double preco;

    private String descricao;

    @NotNull(message = "category é obrigatória")
    private CategoryDTO category;

}
