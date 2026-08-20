package com.fintech.wallet.service;

import com.fintech.wallet.request.TransactionRequest;
import com.fintech.wallet.response.TransactionResponse;

public interface TransactionService {
    TransactionResponse transferFunds(TransactionRequest request);
}
