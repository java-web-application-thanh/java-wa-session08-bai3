package com.re.bai3.model;

public class WithdrawTransaction {
    private final long amount;

    public WithdrawTransaction(long amount) {
        this.amount = amount;
    }

    public long getAmount() {
        return amount;
    }
}

