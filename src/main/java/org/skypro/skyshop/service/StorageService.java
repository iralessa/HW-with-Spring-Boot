package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    // Хранилища для продуктов и статей
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    // Конструктор
    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();

        // Заполняем данными
        initTestData();
    }

    // Метод для получения всех продуктов
    public Collection<Product> getAllProducts() {
        return products.values();
    }

    // Метод для получения всех статей
    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    // Новый метод для получения всех Searchable объектов
    public Collection<Searchable> getAllSearchable() {
        List<Searchable> allSearchable = new ArrayList<>();
        allSearchable.addAll(getAllProducts());
        allSearchable.addAll(getAllArticles());
        return allSearchable;
    }

    private void initTestData() {
        // Продукты
        addProduct(new SimpleProduct(UUID.randomUUID(), "Яблоко", 50));
        addProduct(new SimpleProduct(UUID.randomUUID(), "Банан", 70));
        addProduct(new SimpleProduct(UUID.randomUUID(), "Гранат", 200));
        addProduct(new SimpleProduct(UUID.randomUUID(),"Арбуз", 800));
        addProduct(new SimpleProduct(UUID.randomUUID(), "Виноград", 120));
        addProduct(new SimpleProduct(UUID.randomUUID(), "Виноград", 125));

        addProduct(new DiscountedProduct(
                UUID.randomUUID(),
                "Кроссовки",
                5000,
                50
        ));
        addProduct(new FixPriceProduct(
                "Книга",
                UUID.randomUUID()
                ));
        // Статьи
        addArticle(new Article(
                UUID.randomUUID(),
                "Как выбрать кроссовки",
                "Подробное руководство по выбору спортивной обуви..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Фрукты - наши друзья",
                "Обзор полезных свойств яблок, бананов и других фруктов..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Арбузная диета",
                "Вся польза арбузной диеты..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Ананасовый сок! Самая полезная статья про тропические фрукты",
                "Польза ананасового сока..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Выбор правильной обуви для бега",
                "Кроссовки беговые..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Книга - лучший друг",
                "Польза от раннего чтения..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Цветы для жизни и ради жизни",
                "Цветная жизнь..."
        ));
        addArticle(new Article(
                UUID.randomUUID(),
                "Цветы для жизни и ради жизни",
                "Цветная жизнь..."
        ));

        addArticle(new Article(
                UUID.randomUUID(),
                "Для жизни и ради жизни цветы",
                "Цветная жизнь..."
        ));
    }
    private void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    private void addArticle(Article article) {
        articles.put(article.getId(), article);
    }

    public Product getProductById(UUID id) {
        Product product = products.get(id);
        if (product == null) {
            throw new NoSuchProductException("Продукт с ID " + id + " не найден");
        }
        return product;
    }
}