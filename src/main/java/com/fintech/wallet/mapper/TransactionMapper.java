package com.fintech.wallet.mapper;

import com.fintech.wallet.entity.TransactionEntity;
import com.fintech.wallet.response.TransactionResponse;

public class TransactionMapper {
  
    public static TransactionResponse toResponse(TransactionEntity entity) {
        if (entity == null) return null;
        return TransactionResponse.builder()
                .transactionId(entity.getId())
                .sourceWalletId(entity.getSourceWalletId())
                .targetWalletId(entity.getTargetWalletId())
                .amount(entity.getAmount())
                .type(entity.getType())
                .timestamp(entity.getTimestamp())
                .build();
    }
}
