package com.example.account.service;

import java.util.List;
import java.util.UUID;

import com.example.account.domain.Account;
import com.example.account.domain.AccountStatus;
import com.example.account.exception.InvalidAccountStateException;
import com.example.account.repository.AccountRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AccountService {
    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account createAccount(String email) {
        if (repository.existsByEmail(email)) {
            throw new InvalidAccountStateException("Account with email already exists");
        }
        return repository.save(new Account(email));
    }

    @Transactional(readOnly = true)
    public Account getAccountById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account "+id+" not found"));
    }

    public void deleteAccount(UUID id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Account "+id+" not found");
        }
        repository.deleteById(id);
    }

    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    public Account blockAccount(UUID id) {
        Account account = getAccountById(id);
        if (account.getStatus() == AccountStatus.BLOCKED) {
            throw new InvalidAccountStateException("Account " + id + " is already blocked");
        }
        account.setStatus(AccountStatus.BLOCKED);
        return repository.save(account);
    }

    public Account activateAccount(UUID id) {
        Account account = getAccountById(id);
        if (account.getStatus() == AccountStatus.ACTIVE) {
            throw new InvalidAccountStateException("Account " + id + " is already active");
        }
        account.setStatus(AccountStatus.ACTIVE);
        return repository.save(account);
    }

    public Account updateAccountEmail(UUID id, String newEmail) {
        Account account = getAccountById(id);
        if (repository.existsByEmail(newEmail)) {
            throw new InvalidAccountStateException("Account with email already exists");
        }
        account.setEmail(newEmail);
        return repository.save(account);
    }
}
