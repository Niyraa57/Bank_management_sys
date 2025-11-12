package com.example.BankManagementApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BankManagementApp.Entity.Account;
import com.example.BankManagementApp.Service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {
	
	@Autowired
	AccountService service;
	
	@PostMapping("/create")
	public ResponseEntity<Account> createAccount(@RequestBody Account account) {
		Account createdAccount = service.createAccount(account);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdAccount);
	}
	@GetMapping("/{accountNumber}")
	public Account getAccountByAccountNumber(@PathVariable Long accountNumber) {
		return service.getAccountDetailsByAccountNumber(accountNumber);
		
	}
	@GetMapping("/getall")
	public List<Account> getAllAccountDetails(){
		return service.getAllAccountDetails();
	}
	@PutMapping("/deposit/{accountNumber}/{amount}")
	public Account deposit(@PathVariable Long accountNumber, @PathVariable Double amount) {
		return service.depositMoney(accountNumber, amount);
	}
	@PutMapping("/withdraw/{accountNumber}/{amount}")
	public Account withdraw(@PathVariable Long accountNumber, @PathVariable Double amount) {
		return service.withdrawMoney(accountNumber, amount);
	}
	
	@DeleteMapping("/delete/{accountNumber}")
	public ResponseEntity<String> delete(@PathVariable Long accountNumber) {
		service.close(accountNumber);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body("Account Closed");
	}
	
	
	
}
