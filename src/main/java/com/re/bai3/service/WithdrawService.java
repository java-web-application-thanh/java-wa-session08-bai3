package com.re.bai3.service;

import com.re.bai3.dto.WithdrawRequest;
import com.re.bai3.model.WithdrawTransaction;
import com.re.bai3.store.WithdrawStore;
import org.springframework.stereotype.Service;

@Service
public class WithdrawService {

    private final WithdrawStore store;

    public WithdrawService(WithdrawStore store) {
        this.store = store;
    }

    public void withdraw(WithdrawRequest request) {
        // Validation is handled by Bean Validation before this is called.
        store.save(new WithdrawTransaction(request.getWithdrawAmount()));
    }
}

