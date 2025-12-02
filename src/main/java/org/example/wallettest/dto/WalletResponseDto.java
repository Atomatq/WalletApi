package org.example.wallettest.dto;


import java.math.BigDecimal;

public record WalletResponseDto(String walletId, BigDecimal balance) {}
