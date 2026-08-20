package com.fintech.wallet.controller;

import com.fintech.wallet.request.TransactionRequest;
import com.fintech.wallet.response.TransactionResponse;
import com.fintech.wallet.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

  
    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transferFunds(@Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.ok(transactionService.transferFunds(request));
    }
}
