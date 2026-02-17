package com.comio;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class DemoSerial {

	public static void main(String[] args)
	{
		FileOutputStream fos=null;
		ObjectOutputStream oos=null;
	try
	{
		fos=new FileOutputStream(".//Resources//serial.txt//");
		oos =new ObjectOutputStream(fos);
		oos.writeObject(new Account (101,"saving",50000.0f));
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	finally
	{
		try
		{
			fos.close();
			oos.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	}

}
