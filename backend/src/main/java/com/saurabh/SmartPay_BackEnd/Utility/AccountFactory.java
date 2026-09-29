package com.saurabh.SmartPay_BackEnd.Utility;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.saurabh.SmartPay_BackEnd.domain.entities.account.*;
import com.saurabh.SmartPay_BackEnd.repositories.account.AccountRepository;
@Component
public class AccountFactory {
    private final AccountRepository accountRepository;

    @Autowired
    public AccountFactory(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(AccountType type){
        if (type == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }

        Account account;

        account = switch (type){
            case SAVINGS -> new SavingsAccount();
            case CHECKING -> new CheckingAccount();
        };

        // Get the raw number from the DB sequence
        Long seq = accountRepository.getNextAccountNumberSequence();
        // Format to 8 digits
        String formattedNumber = String.format("%08d", seq);
        account.setAccountNumber(formattedNumber);

        return account;
    }
    
}
