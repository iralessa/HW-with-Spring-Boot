package org.skypro.skyshop.model.article;

import org.skypro.skyshop.model.search.Searchable;
import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    // Добавляем поле id
    private final UUID id;
    private final String title;
    private final String text;

    public Article(UUID id, String title, String text) {
        this.id = id;
        this.title = title;
        this.text = text;
    }

    // Геттеры для доступа к полям
    public String getText() {
        return text;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(title, article.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

    @Override
    public String toString() {
        // Форматируем вывод без лишних слов "Название статьи" и "Текст статьи"
        return title + "\n" + text;
    }

    @Override
    public String getSearchTerm() {
        // Объединяем заголовок и текст для поиска в нижнем регистре
        return (title + " " + text).toLowerCase();
    }

    @Override
    public String getContentType() {
        return "СТАТЬЯ";
    }

    @Override
    public String getName() {
        // Имя статьи - это её заголовок
        return title;
    }

    @Override
    public UUID getId() {
        return id;
    }
}