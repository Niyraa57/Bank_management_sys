package com.example.BankManagementApp.Service;

import java.util.List;

import com.example.BankManagementApp.Entity.Account;

public interface AccountService {
	public Account createAccount(Account account);
	public Account getAccountDetailsByAccountNumber(Long accountNumber);
	public List<Account> getAllAccountDetails();
	public Account depositMoney(Long accountNumber,Double amount);
	public Account withdrawMoney(Long accountNumber,Double amount);
	public void close(Long accountNumber);
	
}
