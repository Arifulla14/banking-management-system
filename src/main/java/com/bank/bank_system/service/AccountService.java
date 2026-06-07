package com.bank.bank_system.service;

import com.bank.bank_system.entity.Account;
import java.util.List;

public interface AccountService {

    Account createAccount(Account account);

    List<Account> getAllAccounts();
    Account getAccountById(Long id);
    Account deposit(Long id, double amount);
    Account withdraw(Long id, double amount);
    void deleteAccount(Long id);
    void transfer(Long fromId, Long toId, double amount);
}
