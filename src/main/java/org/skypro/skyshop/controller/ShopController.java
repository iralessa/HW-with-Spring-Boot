package org.skypro.skyshop.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
public class ShopController {
    private final StorageService storageService;
    private final SearchService searchService;
    private final BasketService basketService;  // Добавляем поле для сервиса корзины

    @Autowired
    public ShopController(StorageService storageService, SearchService searchService, BasketService basketService) {
        this.storageService = storageService;
        this.searchService = searchService;
        this.basketService = basketService;
    }

    @GetMapping("/products")
    public Collection<Product> getAllProducts() throws JsonProcessingException  {
        return storageService.getAllProducts();
    }
    @GetMapping("/articles")
    public Collection<Article> getAllArticles()  throws JsonProcessingException {
        return storageService.getAllArticles();
    }
    @GetMapping("/search")
    public List<SearchResult> search(@RequestParam String pattern) throws JsonProcessingException  {
        if (pattern == null) {
            throw new IllegalArgumentException("Pattern cannot be null");
        }
        return searchService.search(pattern);
    }
    // Добавляем метод добавления в корзину
    @GetMapping("/basket/{id}")
    public ResponseEntity<String> addProduct(@PathVariable("id") UUID id) {
        try {
            basketService.addProductToBasket(id);
            return ResponseEntity.ok("УСПЕХ!!! Продукт успешно добавлен"); // Правильно используем ResponseEntity
        } catch (NoSuchProductException e) {
            throw e; // Исключение будет обработано глобальным обработчиком
        }
    }
    @GetMapping("/basketuser")
    public UserBasket getUserBasket()throws JsonProcessingException {
        // логика получения корзины
        return basketService.getUserBasket();
    }
}