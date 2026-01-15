package com.example.account.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.account.domain.Account;
import com.example.account.dto.AccountResponse;
import com.example.account.dto.CreateAccountRequest;
import com.example.account.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountControler {
    private final AccountService accountService;

    public AccountControler(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/create")
    public ResponseEntity<AccountResponse> createAccount(
        @Valid
        @RequestBody
        CreateAccountRequest request
    ) {
        Account account = accountService.createAccount(request.getEmail());
        return new ResponseEntity<>(toResponse(account), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable UUID id) {
        Account account = accountService.getAccountById(id);
        return new ResponseEntity<>(toResponse(account), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<java.util.List<AccountResponse>> getAllAccounts() {
        java.util.List<Account> accounts = accountService.getAllAccounts();
        java.util.List<AccountResponse> responses = accounts.stream()
            .map(this::toResponse)
            .toList();
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    @PatchMapping("/block/{id}")
    public ResponseEntity<AccountResponse> blockAccount(@PathVariable UUID id) {
        Account account = accountService.blockAccount(id);
        return new ResponseEntity<>(toResponse(account), HttpStatus.OK);
    }

    @PatchMapping("/activate/{id}")
    public ResponseEntity<AccountResponse> activateAccount(@PathVariable UUID id) {
        Account account = accountService.activateAccount(id);
        return new ResponseEntity<>(toResponse(account), HttpStatus.OK);
    }

    public AccountResponse toResponse(Account account) {
        return new AccountResponse(
            account.getId(),
            account.getEmail(),
            account.getStatus().name(),
            account.getCreatedAt(),
            account.getBalance()
        );
    }
        
}
