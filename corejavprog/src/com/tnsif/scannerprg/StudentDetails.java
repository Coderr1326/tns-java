package com.tnsif.scannerprg;
import java.util.Scanner;
public class StudentDetails {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the name");
	String name= sc.nextLine();
	System.out.println("Enter the rollno");
	int rollno= sc.nextInt();
	System.out.println("Enter the age");
	int age= sc.nextInt();
	
	System.out.println("Name:"+name);
	System.out.println("Rollno:"+rollno);
	System.out.println("Age:"+age);
}
}
