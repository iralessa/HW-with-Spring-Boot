package org.skypro.skyshop.model.product;

import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final UUID id;
    private final String name;
    private final int price;

    public Product(UUID id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
        // Добавляем проверку на корректность названия
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым, null или состоять только из пробелов"+ "цена продукта"+ getPrice());
        }
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String getSearchTerm() {
        return name.toLowerCase(); // Правильно возвращаем имя в нижнем регистре
    }
    @Override
    public String getContentType() {
        return "ТОВАР"; // Правильно возвращаем тип контента
    }

    @Override
    public String getName() {
        return name; // Правильно возвращаем имя
    }


    // Абстрактный метод для получения цены
    public abstract int getPrice();

    // Абстрактный метод для проверки на специальный товар
    public abstract boolean isSpecial();

    @Override
    public UUID getId() {
        return id;
    }
}