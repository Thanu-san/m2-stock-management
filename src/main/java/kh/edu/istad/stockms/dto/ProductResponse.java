package kh.edu.istad.stockms.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Integer id,
        String skuCode,
        String name,
        String description,
        BigDecimal priceOut,
        Integer alertQuantity,
        Boolean isAvailable,
        String unitOfMeasure
) {
}
