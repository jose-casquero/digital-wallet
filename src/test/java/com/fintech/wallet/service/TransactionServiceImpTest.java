package com.fintech.wallet.service;

import com.fintech.wallet.entity.TransactionEntity;
import com.fintech.wallet.entity.WalletEntity;
import com.fintech.wallet.repository.TransactionRepository;
import com.fintech.wallet.repository.WalletRepository;
import com.fintech.wallet.request.TransactionRequest;
import com.fintech.wallet.response.TransactionResponse;
import com.fintech.wallet.util.InsufficientFundsException;
import com.fintech.wallet.util.TransactionType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceImpTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionServiceImp transactionService;

    private WalletEntity sourceWallet;
    private WalletEntity targetWallet;
    private TransactionRequest request;

    @BeforeEach
    void setUp() {
        sourceWallet = WalletEntity.builder().id(1L).userId("u1").balance(new BigDecimal("100.00")).build();
        targetWallet = WalletEntity.builder().id(2L).userId("u2").balance(new BigDecimal("50.00")).build();

        request = new TransactionRequest();
        request.setSourceWalletId(1L);
        request.setTargetWalletId(2L);
        request.setAmount(new BigDecimal("20.00"));
    }

   
    @Test
    void transferFunds_Success() {
        when(walletRepository.findById(1L)).thenReturn(Optional.of(sourceWallet));
        when(walletRepository.findById(2L)).thenReturn(Optional.of(targetWallet));

        TransactionEntity savedTx = TransactionEntity.builder()
                .id(100L)
                .sourceWalletId(1L)
                .targetWalletId(2L)
                .amount(new BigDecimal("20.00"))
                .type(TransactionType.TRANSFER)
                .timestamp(LocalDateTime.now())
                .build();

        when(transactionRepository.save(any(TransactionEntity.class))).thenReturn(savedTx);

        TransactionResponse response = transactionService.transferFunds(request);

        assertNotNull(response);
        assertEquals(new BigDecimal("20.00"), response.getAmount());
        assertEquals(new BigDecimal("80.00"), sourceWallet.getBalance()); 
        assertEquals(new BigDecimal("70.00"), targetWallet.getBalance()); 
        verify(walletRepository, times(2)).save(any(WalletEntity.class));
    }

 
    @Test
    void transferFunds_ThrowsException_WhenInsufficientFunds() {
        request.setAmount(new BigDecimal("200.00")); // More than balance
        
        when(walletRepository.findById(1L)).thenReturn(Optional.of(sourceWallet));
        when(walletRepository.findById(2L)).thenReturn(Optional.of(targetWallet));

        assertThrows(InsufficientFundsException.class, () -> {
            transactionService.transferFunds(request);
        });

        verify(transactionRepository, never()).save(any(TransactionEntity.class));
    }
}
