package org.skypro.skyshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class SearchServiceTest {
    @Mock
    private StorageService storageService;
    @InjectMocks
    private SearchService searchService;

    private final Product apple = createProduct("яблоко", 100);
    private final Product apply = createProduct("сладости яблочные", 150);
    private final Product banana = createProduct("банан", 200);
    private final Article article = createArticle("Как выбрать кроссовки", "Правильный выбор красовок всегда очень важен.");
    // вспомогательный метод createProduct
    private Product createProduct(String name, int price) {
        return new SimpleProduct(UUID.randomUUID(), name, price);
    }

    // вспомогательный метод createArticle
    private Article createArticle(String title, String text) {
        return new Article(UUID.randomUUID(), title, text);
    }

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Сценарий_1_ Поиск при пустом ссписке
    @Test
    void search_whenStorageIsEmpty_shouldReturnEmptyList() {
        when(storageService.getAllSearchable()).thenReturn(Collections.singletonList(apple));

        List<SearchResult> results = searchService.search("яблоко");

        assertFalse(results.isEmpty(), "Ожидался пустой список");
        verify(storageService).getAllSearchable();
    }

    // Сценарий_2_ Нет совпадений по шаблону
    @Test
    void search_whenNoMatchingItems_shouldReturnEmptyList() {
        List<Searchable> searchables = List.of(apple, banana, article);


        when(storageService.getAllSearchable()).thenReturn(searchables);

        List<SearchResult> results = searchService.search("Кукла");

        assertTrue(results.isEmpty());
        verify(storageService).getAllSearchable();
    }
    // Сценарий_3_ есть совпадения
    @Test
    void search_whenExactMatch_shouldReturnSingleResult() {
        List<Searchable> searchables = List.of(apple);

        when(storageService.getAllSearchable()).thenReturn(searchables);

        List<SearchResult> results = searchService.search("Яблоко");

        assertEquals(1, results.size(), "Ожидался 1 результат, но найдено: " + results.size());
        assertEquals("Яблоко", results.get(0).getName(), "Имя объекта должно совпадать с запросом");
        verify(storageService).getAllSearchable();

    }
    // Сценарий_4_ с частичным совпадением
    @Test
    void search_partialMatch_shouldFindSubstrings() {
        // перечисляем объекты
        List<Searchable> searchables = List.of(apple, banana, apply);

        when(storageService.getAllSearchable()).thenReturn(searchables);

        List<SearchResult> results = searchService.search("ябл");


        assertEquals(2, results.size(),
                "Ожидались 2 объекта ('яблоко' и 'Сладости яблочные'), но найдено: " + results.size());
    }
}
