package objectmethodpckg;

public class Bank {
	int accountno;
	String accountName;
	String accountBranch;
	int accountbalance;
	

	public static void main(String[] args) {
		Bank obj1 = new Bank();
		obj1.accountno=10;
		obj1.accountName="christo";
		obj1.accountbalance=20000;
		obj1.bankDetails();
		
		Bank obj2 = new Bank();
		obj2.accountno=11;
		obj2.accountName="albin";
		obj2.accountbalance=30000;
		obj2.bankDetails();
		

	}
	public void bankDetails() {
		System.out.println("accountno = "+accountno);
		System.out.println("accountName = "+accountName);
		System.out.println("accountbalance = "+accountbalance);
	}

}
