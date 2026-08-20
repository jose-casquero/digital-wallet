package com.fintech.wallet.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class WalletResponse {
    private Long walletId;
    private String userId;
    private BigDecimal balance;
}
