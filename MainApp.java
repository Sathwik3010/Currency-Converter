package CurrencyConverterJava;

import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		CurrencyConverter converter  = new ConverterService();
		
		System.out.print("Enter amount: ");
		double amount = sc.nextDouble();


		System.out.print("From Currency (INR/USD/EUR/GBP): ");
		String from = sc.next().toUpperCase();


		System.out.print("To Currency (INR/USD/EUR/GBP): ");
		String to = sc.next().toUpperCase();


		ConversionThread thread = new ConversionThread(converter, amount, from, to);
		
		thread.start();		
		sc.close();
	}

}
