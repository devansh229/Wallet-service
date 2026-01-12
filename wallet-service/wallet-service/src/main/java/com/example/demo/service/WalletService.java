package com.example.wallet.service;

import com.example.wallet.dto.WalletRequest;
import com.example.wallet.entity.Wallet;
import com.example.wallet.exception.*;
import com.example.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class WalletService {

    private final WalletRepository repository;

    public WalletService(WalletRepository repository) {
        this.repository = repository;
    }

    public Wallet process(WalletRequest request) {

        Wallet wallet = repository.findById(request.getWalletId())
                .orElseThrow(WalletNotFoundException::new);

        if ("WITHDRAW".equalsIgnoreCase(request.getOperationType())) {
            if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                throw new InsufficientBalanceException();
            }
            wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
        } else {
            wallet.setBalance(wallet.getBalance().add(request.getAmount()));
        }

        return repository.save(wallet);
    }

    public Wallet get(UUID id) {
        return repository.findById(id)
                .orElseThrow(WalletNotFoundException::new);
    }
}
