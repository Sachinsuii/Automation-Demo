package objectmethodpckg;

public class Employee {
	int empId;
	String empName;
	int salary;
	String empDesg;

	public static void main(String[] args) {
		Employee ob1 = new Employee();
		ob1.empId=101;
		ob1.empName="sachin";
		ob1.empDesg="Test Engineer";
		//ob1.empDetails();
		
		Employee ob2 = new Employee();
		ob2.empId=102;
		ob2.empName="Shibu";
		ob2.empDesg="Developer";
		//ob2.empDetails();
		
		Employee ob3 = new Employee();
		ob3.empId=103;
		ob3.empName="Sabu";
		ob3.empDesg="Developer";
		ob3.empDetails();
		
		

	}
	public void empDetails() {
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(empDesg);
	}

}
