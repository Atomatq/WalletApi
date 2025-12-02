package org.example.wallettest.mapper;

import org.example.wallettest.dto.WalletResponseDto;
import org.example.wallettest.entity.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WalletMapper {

    @Mapping(target = "walletId", source = "wallet.id")
    WalletResponseDto toDto(Wallet wallet);
}
