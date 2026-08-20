package com.fintech.wallet.service;

import com.fintech.wallet.entity.TransactionEntity;
import com.fintech.wallet.entity.WalletEntity;
import com.fintech.wallet.mapper.TransactionMapper;
import com.fintech.wallet.repository.TransactionRepository;
import com.fintech.wallet.repository.WalletRepository;
import com.fintech.wallet.request.TransactionRequest;
import com.fintech.wallet.response.TransactionResponse;
import com.fintech.wallet.util.InsufficientFundsException;
import com.fintech.wallet.util.TransactionType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceImp implements TransactionService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

   
    @Override
    @Transactional
    public TransactionResponse transferFunds(TransactionRequest request) {
        log.info("Initiating transfer of {} from wallet {} to wallet {}", 
                 request.getAmount(), request.getSourceWalletId(), request.getTargetWalletId());

        WalletEntity sourceWallet = walletRepository.findById(request.getSourceWalletId())
                .orElseThrow(() -> new RuntimeException("Source wallet not found"));

        WalletEntity targetWallet = walletRepository.findById(request.getTargetWalletId())
                .orElseThrow(() -> new RuntimeException("Target wallet not found"));

        if (sourceWallet.getBalance().compareTo(request.getAmount()) < 0) {
            log.error("Insufficient funds in wallet {}", sourceWallet.getId());
            throw new InsufficientFundsException("Insufficient funds for transfer");
        }

        sourceWallet.setBalance(sourceWallet.getBalance().subtract(request.getAmount()));
        targetWallet.setBalance(targetWallet.getBalance().add(request.getAmount()));

        walletRepository.save(sourceWallet);
        walletRepository.save(targetWallet);

        TransactionEntity transaction = TransactionEntity.builder()
                .sourceWalletId(sourceWallet.getId())
                .targetWalletId(targetWallet.getId())
                .amount(request.getAmount())
                .type(TransactionType.TRANSFER)
                .timestamp(LocalDateTime.now())
                .build();

        TransactionEntity savedTx = transactionRepository.save(transaction);
        log.info("Transfer completed successfully with TX_ID: {}", savedTx.getId());

        return TransactionMapper.toResponse(savedTx);
    }
}
