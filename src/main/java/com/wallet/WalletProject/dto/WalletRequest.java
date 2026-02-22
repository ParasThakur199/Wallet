package com.wallet.WalletProject.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.UUID;

import com.wallet.WalletProject.model.OperationType;

public record WalletRequest(
        @NotNull UUID walletId,
        @NotNull OperationType operationType,
        @Positive long amount
) {}
