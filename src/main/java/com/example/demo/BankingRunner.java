package com.example.demo;

import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import com.example.demo.service.BankingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BankingRunner implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final BankingService bankingService;

    public BankingRunner(AccountRepository accountRepository, BankingService bankingService) {
        this.accountRepository = accountRepository;
        this.bankingService = bankingService;
    }

    @Override
    public void run(String... args) {
        Account a1 = accountRepository.save(new Account("Alice", 1000));
        Account a2 = accountRepository.save(new Account("Bob", 500));

        bankingService.transfer(a1.getId(), a2.getId(), 200);

        Account updatedA1 = accountRepository.findById(a1.getId()).orElseThrow();
        Account updatedA2 = accountRepository.findById(a2.getId()).orElseThrow();

        System.out.println(updatedA1.getOwner() + " balance: " + updatedA1.getBalance());
        System.out.println(updatedA2.getOwner() + " balance: " + updatedA2.getBalance());
    }
}