package home.com.proj.smarty.domain.product;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Product {

    Long id;
    String title;
    BigDecimal price;
    String description;
    String category;
    String image;
    Rating rating;

    @Value
    @Builder
    public static class Rating {
        BigDecimal rate;
        Long count;
    }
}

