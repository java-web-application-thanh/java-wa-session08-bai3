package com.re.bai3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import com.re.bai3.validator.MultipleOf;

public class WithdrawRequest {

    @NotNull(message = "withdrawAmount khong duoc null")
    @Min(value = 50_000, message = "withdrawAmount phai >= 50000")
    @MultipleOf(value = 10_000, message = "withdrawAmount phai la boi so cua 10000")
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
