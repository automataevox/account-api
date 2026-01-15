package com.example.account.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.example.account.domain.Account;
import com.example.account.domain.AccountStatus;
import com.example.account.exception.InvalidAccountStateException;
import com.example.account.repository.AccountRepository;

@DataJpaTest
@Import(AccountService.class)
class AccountServiceTest {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountService accountService;

    private Account existingAccount;

    @BeforeEach
    void setUp() {
        accountRepository.deleteAll();
        existingAccount = accountService.createAccount("test@example.com");
    }

    @Test
    void testCreateAccount_Success() {
        Account account = accountService.createAccount("new@example.com");
        assertNotNull(account.getId());
        assertEquals(AccountStatus.ACTIVE, account.getStatus());
        assertEquals(0, account.getBalance().intValue());
    }

    @Test
    void createAccount_DuplicateEmail_ThrowsException() {
        assertThrows(InvalidAccountStateException.class, () -> {
            accountService.createAccount("test@example.com");
        });
    }

    @Test
    void testBlockAccount_Success() {
        Account blockedAccount = accountService.blockAccount(existingAccount.getId());
        assertEquals(AccountStatus.BLOCKED, blockedAccount.getStatus());
    }

    @Test
    void blockAccount_alreadyBlocked_ThrowsException() {
        accountService.blockAccount(existingAccount.getId());
        assertThrows(InvalidAccountStateException.class, () -> {
            accountService.blockAccount(existingAccount.getId());
        });
    }

    @Test
    void testActivateAccount_Success() {
        accountService.blockAccount(existingAccount.getId());
        Account activatedAccount = accountService.activateAccount(existingAccount.getId());
        assertEquals(AccountStatus.ACTIVE, activatedAccount.getStatus());
    }

    @Test
    void activateAccount_alreadyActive_ThrowsException() {
        assertThrows(InvalidAccountStateException.class, () -> {
            accountService.activateAccount(existingAccount.getId());
        }); 
    }

    @Test
    void account_notFound_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            accountService.getAccountById(java.util.UUID.randomUUID());
        });
    }
}