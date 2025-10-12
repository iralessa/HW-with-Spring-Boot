package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    // Приватная статическая финальная константа для фиксированной цены
    private static final int FIXED_PRICE = 55; // Установим какую-то примерную фиксированную цену
    // Добавляем поле id
    public FixPriceProduct(String name, UUID id) {
        super(id, name,FIXED_PRICE);
    }


    @Override
    public int getPrice() {
        return FIXED_PRICE;
    }
    @Override
    public boolean isSpecial() {
        return true;
    }
    @Override
    public String toString() {
        return "Товар с фиксированной ценой -  " + getName() + ": Фиксированная цена " + getPrice()+ " руб.";
    }

}

