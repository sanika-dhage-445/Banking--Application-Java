package com.Exception;

public class InvalidAccountNumberException extends Exception 
{
	private String msg;
	public InvalidAccountNumberException(String msg)
	{
		this.msg=msg;
		
	}
	public String toString()
	{
		return "Problem is......" +msg;
		
	}
}
