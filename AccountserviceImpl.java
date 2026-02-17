
package com.ServiceImpl;

import com.Exception.InvalidAccountNumberException;
import com.Exception.LowBalanceException;
import com.beans.Account;
import com.services.AccountServices;

public class AccountserviceImpl implements AccountServices
{
	//given data to business logic using has a relation 
	Account a;


	public int openAccount(String accType, float amount)
	{
		a=new Account(accType,amount);
		return a.getAccNo();
	}

	
	public float deposit(int accNo, float amount)  throws InvalidAccountNumberException
	{
		float bal=0.0f;
		if(a.getAccNo()==accNo)
		{
			bal=a.getAccBal()+amount;
			a.setAccBal(bal);
		}
		else 
		{
			throw new   InvalidAccountNumberException ("Account number is not valid.....");
		}
		return bal;
		
	}

	public float balEnquiry(int accNo)  throws InvalidAccountNumberException
	{
		float bal=0.0f;
		if(a.getAccNo()==accNo)
		{
			bal=a.getAccBal();
			a.setAccBal(bal);
		}
		else 
		{
			System.out.println("Invalid Account Number please try again");
		}
		return bal;
	}
	public float withdraw (int accNo,float amount) throws InvalidAccountNumberException,LowBalanceException
	{
		float bal=0.0f;
		if(a.getAccNo()==accNo)
		{
			if(amount <=0)
			{
				System.out.println("Invalid withdrawal amount.");
				return -1.0f;
			}
			//Deduct the withdrawal amount
			bal=a.getAccBal()-amount;
			a.setAccBal(bal);
			System.out.println("Withdrawal Successful. remaining balance:"+bal);
		}
		else
		{
			throw new   InvalidAccountNumberException ("Account number is not valid.....");
		}
		return bal;
	}
	

}
