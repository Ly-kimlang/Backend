package com.example.demo.Service;

import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(Integer id) {
        return accountRepository.findById(id);
    }
    /*public Account updateAccount(Integer id, Account NewAccount){
        Account account = getAccountById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));

        account.setAccountName(NewAccount.getAccountName());
        account.setBalance(NewAccount.getBalance());

                return accountRepository.save(account);

    }*/
    public Account updateAccount(Integer id, Account account) {
        Account exitedAccount = accountRepository.findById(id)
                .orElseThrow(()->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));
        exitedAccount.setAccountName(account.getAccountName());
        exitedAccount.setBalance(account.getBalance());
        return accountRepository.save(exitedAccount);
    }
    public void deleteAccount( Integer id){
        Account exitedAccount = accountRepository.findById(id)
                .orElseThrow(()->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));
        accountRepository.delete(exitedAccount);
    }
}