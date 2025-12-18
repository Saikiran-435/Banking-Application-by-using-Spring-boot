package com.spring.boot.service;

import java.util.List;

import com.spring.boot.dto.AccountDto;

public interface AccountService {
   
	AccountDto createAccount(AccountDto accountDto);
	
	AccountDto getAccount(Long id);
	
	AccountDto deposit(Long id, double amount); 
	
	AccountDto withdraw(Long id, double amount);
	
	List<AccountDto> getAllAccounts();
	
	void deleteAccount(Long id);
}
