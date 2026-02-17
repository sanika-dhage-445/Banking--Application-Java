package com.comio;

import java.util.Scanner;

public class scannerDemo1 {

	public static void main(String[] args) {
		
		   try {
	            Scanner sc = new Scanner(System.in);

	            System.out.println("Please Enter Your Name");
	            String name = sc.next();

	            System.out.println("Please enter your age");
	            int age = sc.nextInt();

	            System.out.println("Please enter your salary");
	            float sal = sc.nextFloat();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}

}
