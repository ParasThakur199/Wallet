package com.wallet.WalletProject.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.WalletProject.dto.WalletBalanceResponse;
import com.wallet.WalletProject.dto.WalletRequest;
import com.wallet.WalletProject.service.WalletService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1")
public class WalletController {
	@Autowired
	private WalletService walletService;

    @PostMapping("/wallet")
    public ResponseEntity<Void> update(@RequestBody @Valid WalletRequest request) {
        walletService.process(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<WalletBalanceResponse> balance(@PathVariable UUID id) {
        long balance = walletService.getBalance(id);
        return ResponseEntity.ok(new WalletBalanceResponse(balance));
    }
}
