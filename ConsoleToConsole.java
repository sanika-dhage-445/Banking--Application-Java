package com.comio;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;

public class ConsoleToConsole {

	public static void main(String[] args) {
		
		BufferedInputStream bis=null;
		FileInputStream fis=null;
		BufferedOutputStream bos=null;
	
		try
		{
			fis=new FileInputStream(".//Resources//Data.txt");
			bis=new BufferedInputStream(fis);//chain/ layer
			
			bos=new BufferedOutputStream(System.out);
			
			int i=0;
			while((i=bis.read())!=-1)
			{
				bos.write(i);
				bos.flush();
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try
			{
				bis.close();
				bos.close();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}

}
