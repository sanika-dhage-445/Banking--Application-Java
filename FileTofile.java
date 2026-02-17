package com.comio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;

public class FileTofile {

	public static void main(String[] args) {
		
		RandomAccessFile file=null;
		FileInputStream fis=null;
		FileOutputStream fos=null;
		File f=null;
		try
		{
			f=new File(".//Resouces//Data.txt");
			System.out.println(f.length());
			System.out.println(f.getPath());
			System.out.println(f.canRead());
			System.out.println(f.canWrite());
			System.out.println(f.getName());
			
			
//fis=new FileInputStream(f);
			file =new RandomAccessFile(f,"rw");
			fos=new FileOutputStream(".//Resources//Backup.txt");
			file.seek(5);
			
			int i=0;
			while((i=file.read())!=-1)//-1 always represent the EndOfFile
			{
				fos.write(i);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			//to release Resources
			try {
//			file.close();
//			fos.close();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}

}
