package com.wallet.WalletProject.serviceImpl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wallet.WalletProject.dto.WalletRequest;
import com.wallet.WalletProject.exception.NotFoundException;
import com.wallet.WalletProject.model.OperationType;
import com.wallet.WalletProject.repository.WalletRepository;
import com.wallet.WalletProject.service.WalletService;

import jakarta.transaction.Transactional;

@Service
public class WalletServiceImpl implements WalletService{
	
	@Autowired
	private WalletRepository repository;

    @Transactional
    @Override
    public void process(WalletRequest request) {

        int updated;

        if (request.operationType() == OperationType.DEPOSIT) {
            updated = repository.deposit(request.walletId(), request.amount());
        } else {
            updated = repository.withdraw(request.walletId(), request.amount());
        }

        if (updated == 0) {
            throw new RuntimeException("wallet not found!!");
        }
    }

    @Override
    public long getBalance(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Wallet not found!!"))
                .getBalance();
    }

}
