package oopsconcept;
class Member{
	String name;
	int age;
	long phoneno;
	String address;
	int salary;
	
	public void printDetails() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(phoneno);
		System.out.println(address);
		System.out.println(salary);
	}
}

class Employee extends Member{
	String memberspecialization;
	}


class Manager extends Member{
	String department;
}

public class Membertask {

	public static void main(String[] args) {
		Employee ob = new Employee();
		ob.name = "sachin";
		ob.age = 21;
		ob.salary = 20000;
		ob.address = "Thrissur mannuthy";
		ob.phoneno = 8590764588l;
		ob.memberspecialization = "Manual tester";
		ob.printDetails();
		System.out.println(ob.memberspecialization);
		
		Manager ob1 = new Manager();
		ob1.name = "sarath";
		ob1.age = 22;
		ob1.salary = 30000;
		ob1.address = "kochi";
		ob1.phoneno = 8590764598l;
		ob1.department = "BSC";
		ob1.printDetails();
		System.out.println(ob1.department);
		
		
		

	}

}
