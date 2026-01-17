package com.laura.api.shopping.shopping_api.models.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShopDTO {

    private String id;

    @NotBlank(message = "userIdentifier é obrigatório")
    private String userIdentifier;

    private LocalDateTime date;

    @Valid
    @NotEmpty(message = "Deve haver pelo menos um item")
    private List<ItemDTO> items;

    private Double total;
}
