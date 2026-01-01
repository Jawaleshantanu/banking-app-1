package com.net.java_guides.banking_app.service;

import com.net.java_guides.banking_app.dto.AccountDto;
import com.net.java_guides.banking_app.dto.TransactionDto;
import com.net.java_guides.banking_app.dto.TransferFundDto;
import com.net.java_guides.banking_app.entity.Account;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto deposit(Long id, double amount);

    AccountDto withdraw(Long id, double amount);
    List<AccountDto> getAllAccounts();
    void deleteAccount(Long id);

    void transferFunds(TransferFundDto transferFundDto);
    List<TransactionDto> getAccountTransactions(Long accountId);

}
