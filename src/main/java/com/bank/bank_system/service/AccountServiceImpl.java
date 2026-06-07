package com.bank.bank_system.service;

import com.bank.bank_system.entity.Account;
import com.bank.bank_system.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.bank_system.exception.AccountNotFoundException;
import com.bank.bank_system.exception.InsufficientBalanceException;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Account createAccount(Account account) {

        return accountRepository.save(account);
    }

    @Override
    public List<Account> getAllAccounts() {

        return accountRepository.findAll();
    }
    @Override
    public Account getAccountById(Long id) {

        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with id: " + id));
    }
    @Override
    public Account deposit(Long id, double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with id: " + id));
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }
    @Override
    public Account withdraw(Long id, double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with id: " + id));

        if(account.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);

        return accountRepository.save(account);
    }
    @Override
    public void deleteAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with id: " + id));

        accountRepository.delete(account);
    }
    @Override
    public void transfer(Long fromId, Long toId, double amount) {

        Account fromAccount = accountRepository.findById(fromId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Sender account not found"));

        Account toAccount = accountRepository.findById(toId)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Receiver account not found"));

        if(fromAccount.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        fromAccount.setBalance(
                fromAccount.getBalance() - amount);

        toAccount.setBalance(
                toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);

        accountRepository.save(toAccount);
    }
}
