package com.re.bai3.controller;

import com.re.bai3.dto.WithdrawRequest;
import com.re.bai3.service.WithdrawService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/withdraw")
public class WithdrawController {

    private final WithdrawService withdrawService;

    public WithdrawController(WithdrawService withdrawService) {
        this.withdrawService = withdrawService;
    }

    @PostMapping
    public ResponseEntity<?> withdraw(@Valid @RequestBody WithdrawRequest request) {
        withdrawService.withdraw(request);
        return ResponseEntity.ok(new WithdrawResponse("OK"));
    }

    public record WithdrawResponse(String status) {}
}
