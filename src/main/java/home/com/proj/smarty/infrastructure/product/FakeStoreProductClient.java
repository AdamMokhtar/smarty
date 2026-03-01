package home.com.proj.smarty.infrastructure.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import home.com.proj.smarty.domain.product.Product;

@FeignClient(name = "fakestoreClient", url = "${fakestore.base-url}")
public interface FakeStoreProductClient {

    @GetMapping("/products")
    FakeStoreProductResponse[] getAllProductsRaw();

    @GetMapping("/products/{id}")
    FakeStoreProductResponse getProductByIdRaw(@PathVariable("id") Long id);

    default List<Product> getAllProducts() {
        FakeStoreProductResponse[] response = getAllProductsRaw();
        return FakeStoreProductMapper.toDomain(response);
    }

    default Optional<Product> getProductById(Long id) {
        FakeStoreProductResponse response = getProductByIdRaw(id);
        return Optional.ofNullable(response)
                .map(FakeStoreProductMapper::toDomain);
    }

    record FakeStoreProductResponse(
            Long id,
            String title,
            BigDecimal price,
            String description,
            String category,
            String image,
            Rating rating
    ) {
        record Rating(BigDecimal rate, Long count) {
        }
    }

    static final class FakeStoreProductMapper {

        private FakeStoreProductMapper() {
        }

        static List<Product> toDomain(FakeStoreProductResponse[] responses) {
            return responses == null
                    ? List.of()
                    : List.of(responses).stream()
                    .map(FakeStoreProductMapper::toDomain)
                    .toList();
        }

        static Product toDomain(FakeStoreProductResponse response) {
            if (response == null) {
                return null;
            }
            return Product.builder()
                    .id(response.id())
                    .title(response.title())
                    .price(response.price())
                    .description(response.description())
                    .category(response.category())
                    .image(response.image())
                    .rating(Product.Rating.builder()
                            .rate(response.rating() != null ? response.rating().rate() : null)
                            .count(response.rating() != null ? response.rating().count() : null)
                            .build())
                    .build();
        }
    }
}

