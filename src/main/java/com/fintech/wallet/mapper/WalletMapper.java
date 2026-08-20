package com.fintech.wallet.mapper;

import com.fintech.wallet.entity.WalletEntity;
import com.fintech.wallet.response.WalletResponse;

public class WalletMapper {
  
    public static WalletResponse toResponse(WalletEntity entity) {
        if (entity == null) return null;
        return WalletResponse.builder()
                .walletId(entity.getId())
                .userId(entity.getUserId())
                .balance(entity.getBalance())
                .build();
    }
}
