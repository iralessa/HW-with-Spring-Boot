package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;
    @Autowired
    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    // Метод добавления товара в корзину
    public void addProductToBasket(UUID id) {
        Product product = storageService.getProductById(id);
        if (product == null) {
            throw new NoSuchProductException("Товар не найден");
        }
        productBasket.addProduct(id);
    }
    // Метод получения корзины пользователя
    public UserBasket getUserBasket() {
        Map<UUID, Integer> productsMap = productBasket.getProducts();

        List<BasketItem> basketItems = productsMap.entrySet().stream()
                .map(entry -> new BasketItem(storageService.getProductById(entry.getKey()), entry.getValue()))
                .collect(Collectors.toList());

        return new UserBasket(basketItems);
    }

}