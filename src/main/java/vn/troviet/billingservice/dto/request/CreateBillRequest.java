package vn.troviet.billingservice.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateBillRequest(
        @NotNull UUID contractId,
        @NotNull @Pattern(regexp = "[1-9][0-9]{3}-(0[1-9]|1[0-2])") String billingMonth,
        @NotNull @PositiveOrZero @Max(999999) Integer electricityUnits,
        @NotNull @PositiveOrZero @Max(999999) Integer waterUnits
) {
}
