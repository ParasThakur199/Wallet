package com.wallet.WalletProject.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "wallets")
public class Wallet {

    @Id
    private UUID id;

    @Column(nullable = false)
    private Long balance;

    public Wallet() {}

    public Wallet(UUID id, Long balance) {
        this.id = id;
        this.balance = balance;
    }

    public UUID getId() { return id; }
    public Long getBalance() { return balance; }

    public void setBalance(Long balance) {
        this.balance = balance;
    }
}
