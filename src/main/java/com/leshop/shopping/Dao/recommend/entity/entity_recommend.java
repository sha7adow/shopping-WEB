package com.leshop.shopping.Dao.recommend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonPropertyOrder({"id", "name", "shop", "evaluation", "price", "picture"})
public class entity_recommend {
    @JsonProperty("id")
    private int id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("shop")
    private String shop;

    @JsonProperty("evaluation")
    private String evaluation;

    @JsonProperty("price")
    private String price;

    @JsonProperty("picture")
    private String picture;

    public entity_recommend() {
    }

    public entity_recommend(int id, String name, String shop, String evaluation, String price, String picture) {
        this.id = id;
        this.name = name;
        this.shop = shop;
        this.evaluation = evaluation;
        this.price = price;
        this.picture = picture;
    }

    @Override
    public String toString() {
        return "entity_recommend{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", shop='" + shop + '\'' +
                ", evaluation='" + evaluation + '\'' +
                ", price='" + price + '\'' +
                ", picture='" + picture + '\'' +
                '}';
    }
}