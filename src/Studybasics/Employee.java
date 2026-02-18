package Studybasics;

public class Employee {
	int empId;
	int salary;// instances variables
	String empName;
	String empDesg;

	public static void main(String[] args) {
		Employee ob1 =new Employee();
		ob1.empId=101;
		ob1.empName="sachin";
		ob1.empDesg="tester";
		ob1.empDetails();
		
		Employee ob2 = new Employee();
		ob2.empId=102;
		ob2.empName="sabu";
		ob2.empDesg="tester";
		
		
		
	}
	public void empDetails() {
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(empDesg);
	}
}