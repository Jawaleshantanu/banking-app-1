package com.net.java_guides.banking_app.service.impl;

import com.net.java_guides.banking_app.Exception.AccountException;
import com.net.java_guides.banking_app.dto.AccountDto;
import com.net.java_guides.banking_app.dto.TransactionDto;
import com.net.java_guides.banking_app.dto.TransferFundDto;
import com.net.java_guides.banking_app.entity.Account;
import com.net.java_guides.banking_app.entity.Transaction;
import com.net.java_guides.banking_app.mapper.AccountMapper;
import com.net.java_guides.banking_app.repository.AccountRepository;
import com.net.java_guides.banking_app.repository.TransactionRepository;
import com.net.java_guides.banking_app.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;
    private static final String TRANSACTION_TYPE_DEPOSIT = "DEPOSIT";
    private static final String TRANSACTION_TYPE_WITHDRAW = "WITHDRAW";
    private static final String TRANSACTION_TYPE_TRANSFER = "TRANSFER";
     @Autowired
    public AccountServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
       Account account= accountRepository.findById(id).orElseThrow(()->  new AccountException("Account Does Not Exists"));
        return AccountMapper.mapToDto(account);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {
       Account account =   accountRepository.findById(id).orElseThrow(()-> new AccountException("Account Does Not Exist"));
     double total = account.getBalance() + amount;
     account.setBalance(total);
     Account savedAccount = accountRepository.save(account);
        Transaction transaction= new Transaction();
        transaction.setAccountId(id);
        transaction.setAmount(amount);
        transaction.setTransactionType(TRANSACTION_TYPE_DEPOSIT);
        transaction.setTimeStamp(LocalDateTime.now());
        transactionRepository.save(transaction);
    return AccountMapper.mapToDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
       Account account =   accountRepository.findById(id).orElseThrow(()-> new AccountException("Account Does Not Exist"));
       if(account.getBalance() < amount){
           throw new RuntimeException("Insufficient Amount");
       }
       double total = account.getBalance() - amount;
       account.setBalance(total);
       Account savedAccount = accountRepository.save(account);
       Transaction transaction = new Transaction();
       transaction.setAccountId(id);
       transaction.setAmount(amount);
       transaction.setTransactionType(TRANSACTION_TYPE_WITHDRAW);
       transaction.setTimeStamp(LocalDateTime.now());
       transactionRepository.save(transaction);
        return AccountMapper.mapToDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts =  accountRepository.findAll();
        return accounts.stream().map((account)-> AccountMapper.mapToDto(account))
                .collect(Collectors.toList());

    }

    @Override
    public void deleteAccount(Long id) {
        Account accounts =accountRepository.findById(id).orElseThrow(()-> new AccountException("Account Does Not Exist"));

        accountRepository.deleteById(id);

    }

    @Override
    public void transferFunds(TransferFundDto transferFundDto) {
        // Retrive the Account from which we send the amount
        Account fromAccount =  accountRepository.findById(transferFundDto.fromAccountId()).
                orElseThrow(()-> new AccountException("Account does not exists"));

        //Retirve the account to which we send the amount
        Account  toAccount = accountRepository.findById(transferFundDto.toAccountId())
                .orElseThrow(()-> new AccountException("Account does not exist"));
        if(fromAccount.getBalance() < transferFundDto.amount()){
            throw new RuntimeException("Insufficeient Balance");
        }

       //Debit the amount from account object
        fromAccount.setBalance(fromAccount.getBalance()- transferFundDto.amount());

        // credit the amount to Account object
        toAccount.setBalance(toAccount.getBalance() + transferFundDto.amount());

        // then save the data
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setAccountId(transferFundDto.fromAccountId());
        transaction.setAmount(transferFundDto.amount());
        transaction.setTransactionType(TRANSACTION_TYPE_TRANSFER);
        transaction.setTimeStamp(LocalDateTime.now());

        transactionRepository.save(transaction);



    }

    @Override
    public List<TransactionDto> getAccountTransactions(Long accountId) {
         List<Transaction> transactions = transactionRepository.
                 findByAccountIdOrderByTimeStampDesc(accountId);
        return transactions.stream().
                map((transaction)->convertEntityToDto(transaction) )
                .collect(Collectors.toList());




    }
    private TransactionDto convertEntityToDto(Transaction transaction){
         return new TransactionDto(
                 transaction.getId(),
                 transaction.getAccountId(),
                 transaction.getAmount(),
                 transaction.getTransactionType(),
                 transaction.getTimeStamp()
         );

    }

}
