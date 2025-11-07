package org.skypro.skyshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    // Вспомогательный метод создания продукта
    private Product createProduct(UUID id, String name, int price) {
        return new SimpleProduct(id, name, price);
    }
    // Уникальные ID для каждого продукта
    private final UUID APPLE_ID = UUID.randomUUID();
    private final UUID BANANA_ID = UUID.randomUUID();
    private final UUID PEAR_ID = UUID.randomUUID();

    // Создание продуктов с разными ID
    private final Product apple = createProduct(APPLE_ID, "яблоко", 100);
    private final Product banana = createProduct(BANANA_ID, "банан", 200);
    private final Product pear = createProduct(PEAR_ID, "груша", 150);

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    // Сценарий 1: Добавление несуществующего товара (исключение)
    @Test
    void addProductToBasket_nonExistingProduct_throwsNoSuchProductException() {
        UUID nonExistingId = UUID.randomUUID();
        when(storageService.getProductById(nonExistingId)).thenReturn(null);
        assertThrows(
                NoSuchProductException.class,
                () -> basketService.addProductToBasket(nonExistingId)
        );
        // Проверяем, что метод addProduct() не был вызван для несуществующего товара
        verify(productBasket, never()).addProduct(nonExistingId);
    }
    // Сценарий 2: Добавление существующего товара (вызов addProduct у корзины)
    @Test
    void addProductToBasket_existingProduct_callsAddProduct() {
        // Настраиваем мок: товар существует
        when(storageService.getProductById(APPLE_ID)).thenReturn(apple);

        // Выполняем действие
        basketService.addProductToBasket(APPLE_ID);

        // Проверяем, что addProduct был вызван ровно 1 раз
        verify(productBasket, times(1)).addProduct(APPLE_ID);
    }
    // Сценарий 3: Пустая корзина (getUserBasket возвращает пустую корзину)
    @Test
    void getUserBasket_emptyBasket_returnsEmptyUserBasket() {
        // Настраиваем мок: корзина пуста
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());
        UserBasket basket = basketService.getUserBasket();
        // Проверяем результат
        assertNotNull(basket);
        assertTrue(basket.getItems().isEmpty());
        verify(productBasket).getProducts();
    }
    // Сценарий 4: Корзина с товарами → getUserBasket возвращает корректную корзину
    @Test
    void getUserBasket_nonEmptyBasket_returnsCorrectUserBasket() {
        // Настраиваем корзину: 2 яблока + 1 банан
        Map<UUID, Integer> productsInBasket = Map.of(
                APPLE_ID, 2,
                BANANA_ID, 1
        );
        when(productBasket.getProducts()).thenReturn(productsInBasket);
        // Настраиваем storageService: возвращает реальные продукты
        when(storageService.getProductById(APPLE_ID)).thenReturn(apple);
        when(storageService.getProductById(BANANA_ID)).thenReturn(banana);

        // Получаем корзину
        UserBasket basket = basketService.getUserBasket();

        assertThat(basket.getItems())
                .hasSize(2)
                .anySatisfy(item -> {
                    assertThat(item.getProduct()).isEqualTo(apple);
                    assertThat(item.getQuantity()).isEqualTo(2);
                })
                .anySatisfy(item -> {
                    assertThat(item.getProduct()).isEqualTo(banana);
                    assertThat(item.getQuantity()).isEqualTo(1);
                });

        // Убедимся, что все вызовы были сделаны
        verify(productBasket).getProducts();
        verify(storageService).getProductById(APPLE_ID);
        verify(storageService).getProductById(BANANA_ID);
    }
}