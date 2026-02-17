package com.services;

import com.Exception.InvalidAccountNumberException;
import com.Exception.LowBalanceException;

//menu card of Business logic methods.
public interface AccountServices 
{
	int openAccount(String accType,float amount);
	float deposit(int accNo,float amount) throws InvalidAccountNumberException;
	float balEnquiry(int accNo) throws InvalidAccountNumberException;
	float withdraw(float amount,int accNo) throws InvalidAccountNumberException,LowBalanceException;
	

}
