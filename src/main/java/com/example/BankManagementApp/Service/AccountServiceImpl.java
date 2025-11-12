package com.example.BankManagementApp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BankManagementApp.Entity.Account;
import com.example.BankManagementApp.repo.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	AccountRepository repo;
	@Override
	public Account createAccount(Account account) {
		return  repo.save(account);
	}

	@Override
	public Account getAccountDetailsByAccountNumber(Long accountNumber) {
		Optional<Account> account = repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account not Found");
		}
		Account accountFound = account.get();
		return accountFound;
	}

	@Override
	public List<Account> getAllAccountDetails() {
		return repo.findAll();
	}

	@Override
	public Account depositMoney(Long accountNumber, Double amount) {
		Optional<Account> account = repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account not Found");
		}
		Account accountPresent = account.get();
		Double newBalance = accountPresent.getAccount_balance() + amount;
		accountPresent.setAccount_balance(newBalance);
		return repo.save(accountPresent);
	}

	@Override
	public Account withdrawMoney(Long accountNumber, Double amount) {
		Optional<Account> account = repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account not Found");
		}
		Account accountPresent = account.get();
		Double newBalance = accountPresent.getAccount_balance() - amount;
		accountPresent.setAccount_balance(newBalance);
		return repo.save(accountPresent);
	}

	@Override
	public void close(Long accountNumber) {
		repo.delete(getAccountDetailsByAccountNumber(accountNumber));
	}

}
