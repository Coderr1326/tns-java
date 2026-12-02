package com.tnsif.polymorphism;

class Calculator{
	int add(int a, int b) {
		return a+b;
	}
	int add(int a, int b, int c) {
		return a+b+c;
	}
	double add(double a, double b) {
		return a+b;
	}
}
public class Polydemo {
public static void main(String[] args) {
	Calculator c = new Calculator();
	int s = c.add(2, 3);
	int t= c.add(5, 6,7);
	double u= c.add(3.1,5.4);
	System.out.println(" "+s+" "+t+" "+u);
}
}
