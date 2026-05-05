package com.example.ktthss16.service;

import com.example.ktthss16.entity.Wallet;
import com.example.ktthss16.repository.WalletRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        Wallet fromWallet = walletRepository.findById(fromWalletId).orElseThrow();
        Wallet toWallet = walletRepository.findById(toWalletId).orElseThrow();

        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));

        if (true) {
            throw new RuntimeException("Loi he thong");
        }
        toWallet.setBalance(toWallet.getBalance().add(amount));
        walletRepository.save(fromWallet);
        walletRepository.save(toWallet);
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("log: " + message);
    }
}

