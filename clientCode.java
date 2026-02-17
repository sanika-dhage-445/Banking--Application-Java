package com.client;

import com.Exception.InvalidAccountNumberException;
import com.aspect.objectProvider;
import com.services.AccountServices;

public class clientCode {

	public static void main(String[] args)
	{
		AccountServices Bank=objectProvider.create_object();
		int accNo =Bank.openAccount("Demat", 5000.0f);
		System.out.println("Account created sucessfully ....with accNo"+accNo);
		
		try
		{
			float currentBal=Bank.deposit(1000001,accNo);
		}
		catch(  InvalidAccountNumberException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
