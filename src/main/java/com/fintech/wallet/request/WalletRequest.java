package com.fintech.wallet.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class WalletRequest {
    @NotBlank(message = "User ID cannot be empty")
    private String userId;
}
