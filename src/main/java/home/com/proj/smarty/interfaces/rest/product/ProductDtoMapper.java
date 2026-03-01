package home.com.proj.smarty.interfaces.rest.product;

import java.util.List;

import home.com.proj.smarty.domain.product.Product;
import home.com.proj.smarty.interfaces.rest.product.dto.ProductResponse;

final class ProductDtoMapper {

    private ProductDtoMapper() {
    }

    static ProductResponse toResponse(Product product) {
        if (product == null) {
            return null;
        }

        return ProductResponse.builder()
                .id(product.getId())
                .title(product.getTitle())
                .price(product.getPrice())
                .description(product.getDescription())
                .category(product.getCategory())
                .image(product.getImage())
                .rating(product.getRating() == null ? null :
                        ProductResponse.RatingResponse.builder()
                                .rate(product.getRating().getRate())
                                .count(product.getRating().getCount())
                                .build())
                .build();
    }

    static List<ProductResponse> toResponseList(List<Product> products) {
        return products == null
                ? List.of()
                : products.stream()
                .map(ProductDtoMapper::toResponse)
                .toList();
    }
}

