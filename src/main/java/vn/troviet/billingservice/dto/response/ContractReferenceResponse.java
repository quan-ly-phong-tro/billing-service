package vn.troviet.billingservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record ContractReferenceResponse(
        UUID id, UUID roomId, UUID tenantAccountId,
        BigDecimal monthlyRent, BigDecimal electricityUnitPrice, BigDecimal waterUnitPrice
) {
}
