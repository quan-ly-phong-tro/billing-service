package vn.troviet.billingservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record RoomRatesResponse(
        UUID id,
        BigDecimal monthlyRent,
        BigDecimal electricityUnitPrice,
        BigDecimal waterUnitPrice
) {
}
