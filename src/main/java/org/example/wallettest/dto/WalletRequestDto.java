package org.example.wallettest.dto;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import org.example.wallettest.OperationType;
import org.hibernate.validator.constraints.UUID;

import java.math.BigDecimal;

public record WalletRequestDto(
        @UUID
        @NotNull
        String walletId,
        @NotNull
        @Enumerated
        OperationType operationType,
        @NotNull
        @DecimalMin(value = "0.1")
        BigDecimal amount
) {
}
