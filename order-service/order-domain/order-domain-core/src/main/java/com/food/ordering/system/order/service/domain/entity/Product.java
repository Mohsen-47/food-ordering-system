package com.food.ordering.system.order.service.domain.entity;

import com.food.ordering.system.domain.entity.BaseEntity;
import com.food.ordering.system.domain.valueObject.Money;
import com.food.ordering.system.domain.valueObject.ProductId;

import java.util.UUID;

public class Product extends BaseEntity<ProductId> {
    private String name;
    private Money price;

    public Product(ProductId productId,Money price, String name) {
        super.setId(productId);
        this.price = price;
        this.name = name;
    }

    public Product(ProductId productId) {
        super.setId(productId);
    }

    public void updateConfirmedNameAndPrice(String name,Money price) {
        this.price = price;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Money getPrice() {
        return price;
    }
}
