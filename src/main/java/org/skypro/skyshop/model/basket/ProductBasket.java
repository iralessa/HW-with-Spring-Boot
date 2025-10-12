package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@SessionScope // Обеспечивает создание отдельного экземпляра корзины для каждой сессии
// Данные корзины будут сохраняться в течение всей сессии пользователя
public class ProductBasket {
    // Храним мапу с id товара и количеством
    private final Map<UUID, Integer> products = new HashMap<>();

    // Метод добавления продукта в корзину
    public void addProduct(UUID id) {
        // Если товар уже есть в корзине, увеличиваем количество
        if (products.containsKey(id)) {
            products.put(id, products.get(id) + 1);
        } else {
            // Иначе добавляем с количеством 1
            products.put(id, 1);
        }
    }

    // Метод получения всех продуктов в корзине
    public Map<UUID, Integer> getProducts() {
        // Возвращаем неизменяемую копию мапы
        return Collections.unmodifiableMap(products);
    }
}

