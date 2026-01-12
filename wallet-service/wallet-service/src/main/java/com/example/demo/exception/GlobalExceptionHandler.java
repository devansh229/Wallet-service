package com.example.wallet.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WalletNotFoundException.class)
    public ResponseEntity<String> walletNotFound() {
        return ResponseEntity.status(404).body("Wallet not found");
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<String> insufficientBalance() {
        return ResponseEntity.badRequest().body("Insufficient balance");
    }
}
