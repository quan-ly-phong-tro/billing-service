package vn.troviet.billingservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record BillResponse(
        UUID id, UUID contractId, String billingMonth, int electricityUnits, int waterUnits, BigDecimal total
) {
}
