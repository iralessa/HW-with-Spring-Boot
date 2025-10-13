package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {
    // Поле для хранения цены (если нужно)
    private final int price;

    public SimpleProduct(UUID id, String name, int price) {
        super(id, name, price);
        // Добавляем проверку цены
        if (price <= 0) {
            throw new IllegalArgumentException("Цена продукта " + name + " должна быть строго больше 0");
        }
        this.price = price; // Сохраняем цену в поле класса
    }


    // Переопределяем абстрактный метод getPrice()
    @Override
    public int getPrice() {
        return this.price; // Возвращаем сохраненное значение цены
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public String toString() {
        return "Товар " + getName() + ": " + getPrice() + " руб.";
    }
}