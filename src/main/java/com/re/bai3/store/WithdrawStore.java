package com.re.bai3.store;

import com.re.bai3.model.WithdrawTransaction;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class WithdrawStore {
    private final List<WithdrawTransaction> txs = new ArrayList<>();

    public void save(WithdrawTransaction tx) {
        txs.add(tx);
    }

    public List<WithdrawTransaction> findAll() {
        return Collections.unmodifiableList(txs);
    }
}

