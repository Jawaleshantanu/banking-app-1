package com.net.java_guides.banking_app.controller;

import com.net.java_guides.banking_app.dto.AccountDto;
import com.net.java_guides.banking_app.dto.TransactionDto;
import com.net.java_guides.banking_app.dto.TransferFundDto;
import com.net.java_guides.banking_app.entity.Account;
import com.net.java_guides.banking_app.entity.Transaction;
import com.net.java_guides.banking_app.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
   //Add Account RestAPI
    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }
    // Get Account By id
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccoundById(@PathVariable Long id){
        AccountDto accountDto = accountService.getAccountById(id);
        return  ResponseEntity.ok(accountDto);

    }
    //Deposit Account Amount REST API
    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request){
       AccountDto accountDto=  accountService.deposit(id,request.get("amount"));
       return ResponseEntity.ok(accountDto);

    }
//Withdraw Amount RestApi
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto>withdraw(@PathVariable Long id,@RequestBody Map<String,Double> request){
        AccountDto accountDto = accountService.withdraw(id, request.get("amount"));
        return ResponseEntity.ok(accountDto);
    }
    //getAllAccount RestAPI
    @GetMapping()
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto> accountDto= accountService.getAllAccounts();
        return ResponseEntity.ok(accountDto);
    }
    //Delete Account Rest API
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
          accountService.deleteAccount(id);
          return ResponseEntity.ok("Account is Deleted Successfully");
    }


    // build transfer fund rest Api
    @PostMapping("/transfer")
    public ResponseEntity<String> transferFund(@RequestBody TransferFundDto transferFundDto){
        accountService.transferFunds(transferFundDto);
        return ResponseEntity.ok("Transfer Funds Successfully");
    }
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionDto>> fetchAccountTransactions(@PathVariable("id") Long accountId){
        List<TransactionDto> transaction =accountService.getAccountTransactions(accountId);
        return ResponseEntity.ok(transaction);
    }

}
