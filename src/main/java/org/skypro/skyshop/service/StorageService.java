package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class StorageService {
    private final Map<UUID, Product> productStorage;
    private final Map<UUID, Article> articleStorage;

    public StorageService() {
        this.productStorage = new HashMap<>();
        this.articleStorage = new HashMap<>();
        initTestData();
    }

    private void initTestData() {
        productStorage.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Хлеб", 50));
        productStorage.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Молоко", 80));
        productStorage.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Сыр", 200, 20));
        productStorage.put(UUID.randomUUID(), new FixPriceProduct(UUID.randomUUID(), "Мясо"));
        productStorage.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Рыба", 250, 10));

        articleStorage.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Польза хлеба", "Хлеб — источник углеводов и витаминов группы B."));
        articleStorage.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Молочные продукты", "Молоко и сыр содержат кальций, необходимый для костей."));
        articleStorage.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Рыба и омега-3", "Рыба богата омега-3 жирными кислотами, полезными для сердца."));
    }

    public Collection<Product> getAllProducts() {
        return productStorage.values();
    }

    public Collection<Article> getAllArticles() {
        return articleStorage.values();
    }

    public Collection<Searchable> getAllSearchables() {
        List<Searchable> result = new ArrayList<>();
        result.addAll(productStorage.values());
        result.addAll(articleStorage.values());
        return result;
    }
}