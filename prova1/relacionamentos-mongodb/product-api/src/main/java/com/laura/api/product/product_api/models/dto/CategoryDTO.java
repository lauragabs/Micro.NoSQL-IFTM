package com.laura.api.product.product_api.models.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {

    private String id;

    @NotBlank(message = "nome é obrigatório")
    private String nome;

}
