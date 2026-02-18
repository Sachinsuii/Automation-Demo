package Studybasics;

public class Constructoremployee {
	int empId;
	String empName;
	
	public Constructoremployee(int empId,String empName) {
		this.empId=empId;  //To point out the instance variables
		this.empName=empName;
	}
	
	public void Display() {
		System.out.println("Employee Id = "+empId);
		System.out.println("Employee Name = "+empName);
	}

	public static void main(String[] args) {
		Constructoremployee ob = new Constructoremployee(10,"sachin");
		ob.Display();
		Constructoremployee ob1 = new Constructoremployee(11,"sabu");
		ob1.Display();
		
		

	}

}
