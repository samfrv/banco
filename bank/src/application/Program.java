package application;

import java.util.Locale;
import java.util.Scanner;

import entitites.Account;

public class Program {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Account account;
		
		System.out.println("Enter account number: ");
		int accountNumber = sc.nextInt();
		System.out.println("Enter account holder: ");
		sc.nextLine();
		String name = sc.nextLine();
		System.out.println("Is there na initial deposit (y/n)?");
		char option = sc.next().charAt(0);
		double initialDeposit = 0;
		
		
		
		if (option == 'y') {
			
			System.out.println("Enter initial deposit value: ");
			initialDeposit = sc.nextDouble();
			account = new Account(accountNumber, name, initialDeposit);
	
			
		}
		
		else {
			account = new Account(accountNumber, name);
			
		}
		
		System.out.println("Account data:");
		System.out.println(account);
		
		
		System.out.println("Enter a deposit value:");
		double depositValue = sc.nextDouble();
		account.deposit(depositValue);
		System.out.println(account);
		
		System.out.println();
		System.out.println("Enter a withdraw value:");
		double withDrawValue = sc.nextDouble();
		account.withDrawal(withDrawValue);
		System.out.println("Update account data: ");
		System.out.println(account);
		
		sc.close();
		
		
		
	}
}
