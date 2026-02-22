package com.wallet.WalletProject.service;

import java.util.UUID;

import com.wallet.WalletProject.dto.WalletRequest;

public interface WalletService {
	 public void process(WalletRequest request);
	 public long getBalance(UUID id);
}
