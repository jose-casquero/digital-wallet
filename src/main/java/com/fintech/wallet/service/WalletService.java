package com.fintech.wallet.service;

import com.fintech.wallet.request.WalletRequest;
import com.fintech.wallet.response.WalletResponse;

public interface WalletService {
    WalletResponse createWallet(WalletRequest request);
    WalletResponse getWalletById(Long id);
}
