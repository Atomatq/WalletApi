package org.example.wallettest.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.wallettest.dto.WalletRequestDto;
import org.example.wallettest.dto.WalletResponseDto;
import org.example.wallettest.entity.Wallet;
import org.example.wallettest.mapper.WalletMapper;
import org.example.wallettest.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletMapper walletMapper;
    private WalletRepository walletRepository;
    private WalletOperations walletOperations;

    public WalletService(
            WalletRepository walletRepository,
            WalletMapper walletMapper, WalletOperations walletOperations
    ) {
        this.walletRepository = walletRepository;
        this.walletMapper = walletMapper;
        this.walletOperations = walletOperations;
    }

    public WalletResponseDto getWallet(String walletId) {
        Wallet wallet = walletRepository.findById(UUID.fromString(walletId))
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found by id: " + walletId));
        return walletMapper.toDto(wallet);
    }

    @Transactional
    public WalletResponseDto processTransaction(WalletRequestDto walletRequestDto) {
        Wallet wallet = walletRepository.findByIdForUpdate(UUID.fromString(walletRequestDto.walletId()))
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found by id: " + walletRequestDto.walletId()));
        switch (walletRequestDto.operationType()){
            case DEPOSIT -> walletOperations.deposit(wallet, walletRequestDto.amount());
            case WITHDRAW -> walletOperations.withdraw(wallet, walletRequestDto.amount());
        }
        wallet.setModifiedAt(ZonedDateTime.now());
        walletRepository.save(wallet);
        return walletMapper.toDto(wallet);
    }

}
