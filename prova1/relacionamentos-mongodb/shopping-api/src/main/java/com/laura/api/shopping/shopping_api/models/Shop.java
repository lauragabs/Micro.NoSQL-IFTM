package com.laura.api.shopping.shopping_api.models;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "shop")
public class Shop {

    @Id
    private String id;

    @Field("user_identifier")
    private String userIdentifier;

    @Field("date")
    private LocalDateTime date;

    @Field("itens")
    private List<Item> items;

    @Field("total")
    private Double total;

}
