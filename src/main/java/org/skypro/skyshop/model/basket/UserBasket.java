package org.skypro.skyshop.model.basket;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public final class UserBasket {
    private final List<BasketItem> items;
    private final double total;

    public UserBasket(List<BasketItem> items) {
        this.items = List.copyOf(items);
        this.total = calculateTotal(items);
    }

    private double calculateTotal(List<BasketItem> items) {
        return items.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }

    public List<BasketItem> getItems() {
        return List.copyOf(items);
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "UserBasket{" +
                "items=" + items.stream()
                .map(BasketItem::toString)
                .collect(Collectors.joining(", ", "[", "]")) +
                ", total=" + total +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserBasket that = (UserBasket) o;
        return Double.compare(that.total, total) == 0 &&
                items.equals(that.items);
    }
}