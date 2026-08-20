package com.fintech.wallet.service;

import com.fintech.wallet.entity.WalletEntity;
import com.fintech.wallet.repository.WalletRepository;
import com.fintech.wallet.request.WalletRequest;
import com.fintech.wallet.response.WalletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class WalletServiceImpTest {

    @Mock
    private WalletRepository walletRepository;

    @InjectMocks
    private WalletServiceImp walletService;

    private WalletRequest request;
    private WalletEntity entity;

    @BeforeEach
    void setUp() {
        request = new WalletRequest();
        request.setUserId("user123");

        entity = WalletEntity.builder()
                .id(1L)
                .userId("user123")
                .balance(BigDecimal.ZERO)
                .build();
    }

   
    @Test
    void createWallet_Success() {
        when(walletRepository.findByUserId("user123")).thenReturn(Optional.empty());
        when(walletRepository.save(any(WalletEntity.class))).thenReturn(entity);

        WalletResponse response = walletService.createWallet(request);

        assertNotNull(response);
        assertEquals("user123", response.getUserId());
        assertEquals(BigDecimal.ZERO, response.getBalance());
        verify(walletRepository, times(1)).save(any(WalletEntity.class));
    }

    @Test
    void createWallet_ThrowsException_WhenUserExists() {
        when(walletRepository.findByUserId("user123")).thenReturn(Optional.of(entity));

        Exception exception = assertThrows(RuntimeException.class, () -> {
            walletService.createWallet(request);
        });

        assertEquals("Wallet already exists for this user", exception.getMessage());
        verify(walletRepository, never()).save(any(WalletEntity.class));
    }
}
