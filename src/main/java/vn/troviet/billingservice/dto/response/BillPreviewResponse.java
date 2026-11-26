package vn.troviet.billingservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record BillPreviewResponse(
        UUID contractId,
        UUID roomId,
        BigDecimal monthlyRent,
        BigDecimal electricityUnitPrice,
        BigDecimal waterUnitPrice
) {
}
