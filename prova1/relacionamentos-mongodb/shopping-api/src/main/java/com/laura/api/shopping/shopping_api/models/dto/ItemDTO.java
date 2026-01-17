package com.laura.api.shopping.shopping_api.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDTO {

    @NotBlank(message = "productIdentifier é obrigatório")
    private String productIdentifier;

    @NotNull(message = "price é obrigatório")
    private Double price;
}
