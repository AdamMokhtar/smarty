package home.com.proj.smarty.application.product;

import java.util.List;
import java.util.Objects;

import lombok.AllArgsConstructor;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import home.com.proj.smarty.domain.product.Product;
import home.com.proj.smarty.infrastructure.product.FakeStoreProductClient;

@Service
public class ProductService {

    private static final String PRODUCTS_CACHE = "products";

    private final FakeStoreProductClient fakeStoreProductClient;
    private final CacheManager cacheManager;

    public ProductService(FakeStoreProductClient fakeStoreProductClient, CacheManager cacheManager) {
        this.fakeStoreProductClient = fakeStoreProductClient;
        this.cacheManager = cacheManager;
    }

    public List<Product> getAllProducts() {
        List<Product> products = fakeStoreProductClient.getAllProducts();

        if (cacheManager.getCache(PRODUCTS_CACHE) != null) {
            products.forEach(product ->
                    Objects.requireNonNull(cacheManager.getCache(PRODUCTS_CACHE)).put(product.getId(), product)
            );
        }

        return products;
    }

    @Cacheable(cacheNames = PRODUCTS_CACHE, key = "#id")
    public Product getProductById(Long id) {
        return fakeStoreProductClient.getProductById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}

