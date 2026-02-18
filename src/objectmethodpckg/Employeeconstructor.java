package objectmethodpckg;

public class Employeeconstructor {
	int empid;
	String empName;
	
	public Employeeconstructor(int empid,String empName) {
		this.empid=empid;
		this.empName=empName;
		
		
		
	}
	
	public void printDetails() {
		System.out.println("Employee ID = "+empid);
		System.out.println("Employee Name = "+empName);
	}
	

	public static void main(String[] args) {
		Employeeconstructor ob1 = new Employeeconstructor(101,"sachin");
			ob1.printDetails();
		Employeeconstructor ob2 = new Employeeconstructor(102,"sara");
		    ob2.printDetails();
		
		


	}

}
