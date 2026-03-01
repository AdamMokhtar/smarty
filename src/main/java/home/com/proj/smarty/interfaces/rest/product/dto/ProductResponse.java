package home.com.proj.smarty.interfaces.rest.product.dto;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ProductResponse {

    Long id;
    String title;
    BigDecimal price;
    String description;
    String category;
    String image;
    RatingResponse rating;

    @Value
    @Builder
    public static class RatingResponse {
        BigDecimal rate;
        Long count;
    }
}

