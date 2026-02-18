package oopsconcept;

import java.util.Scanner;

interface Bank{
	public void accDetails();
	public void deposit();
	public void withdraw();
	public void balance();
}
class FederalBank implements Bank{
	
	int accountnum;
	int balance = 100000;
	static String bankname = "FederalBank";
	int withdraw;
	int deposit;
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void accDetails() {
		System.out.println("Enter your account number : ");
		accountnum = sc.nextInt();
		System.out.println("Your account details are: "+"\n"+accountnum+"\n"+"current balance="+balance+"\n"+bankname);
	}
	@Override
	public void balance() {
		System.out.println("You current balance is :"+balance);
	}
	@Override
	public void withdraw() {
		System.out.println("Enter the amount to Withdraw : ");
		withdraw=sc.nextInt();
		balance = balance-withdraw;
		System.out.println("your final balance is :"+balance);
	}
	@Override
	public void deposit() {
		System.out.println("Enter the amount to Deposit : ");
		deposit = sc.nextInt();
		balance = balance + deposit;
		System.out.println("Your final balance is : "+balance);
		
	}		
	}
public class Interfacebanktask {

	public static void main(String[] args) {
		FederalBank ob = new FederalBank();
		ob.accDetails();
		ob.balance();
		ob.withdraw();
		ob.deposit();
	}

}
