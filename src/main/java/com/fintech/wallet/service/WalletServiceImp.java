package com.fintech.wallet.service;

import com.fintech.wallet.entity.WalletEntity;
import com.fintech.wallet.mapper.WalletMapper;
import com.fintech.wallet.repository.WalletRepository;
import com.fintech.wallet.request.WalletRequest;
import com.fintech.wallet.response.WalletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class WalletServiceImp implements WalletService {

    private final WalletRepository walletRepository;

   
    @Override
    public WalletResponse createWallet(WalletRequest request) {
        log.info("Creating wallet for user: {}", request.getUserId());
        
        if (walletRepository.findByUserId(request.getUserId()).isPresent()) {
            log.error("User {} already has a wallet", request.getUserId());
            throw new RuntimeException("Wallet already exists for this user");
        }

        WalletEntity newWallet = WalletEntity.builder()
                .userId(request.getUserId())
                .balance(BigDecimal.ZERO)
                .build();

        WalletEntity savedWallet = walletRepository.save(newWallet);
        log.info("Wallet created successfully with ID: {}", savedWallet.getId());
        
        return WalletMapper.toResponse(savedWallet);
    }

  
    @Override
    public WalletResponse getWalletById(Long id) {
        log.info("Fetching wallet with ID: {}", id);
        WalletEntity wallet = walletRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
        return WalletMapper.toResponse(wallet);
    }
}
