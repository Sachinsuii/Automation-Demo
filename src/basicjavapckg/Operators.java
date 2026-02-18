package basicjavapckg;

public class Operators {

	public static void main(String[] args) {
		// Arithmetic operators
		
		int a=20;
		int b=10;
		
		
		System.out.println("value of a+b="+(a+b));
	    System.out.println("value of a-b="+(a-b));
	    System.out.println("value of a*b="+(a*b));
	    System.out.println("value of a/b="+(a/b));//returns quotient
	    System.out.println("value of a%b="+(a%b)); //returns reminder
	    
	    //Relational operators
	    
	    int v1=30,v2=25;
	    
	    
	    System.out.println("v1>v2="+(v1>v2));
	    System.out.println("v1<v2="+(v1<v2));
	    System.out.println("v1<=v2="+(v1<=v2));
	    System.out.println("v1>=v2="+(v1>=v2));
	    System.out.println("v1!=v2="+(v1!=v2));
	    System.out.println("v1==v2="+(v1==v2));
	    
	    //Assignment operators
	    int c=a; //c=20
	    System.out.println(a+=b); //a=a+b
	    System.out.println(a-=b); //a=a-b
	    System.out.println(a*=b); //a=a*b
	    System.out.println(a/=b); //a=a/b
	    
	    //Logical operators
	    String userName="Sachin";
	    String passWord="Sachin123";
	    
	    System.out.println(userName=="Sachin"&&passWord=="sachin123");//false
	    System.out.println(userName=="Sachin"||passWord=="sachin123");//true
	    System.out.println(!(userName=="Sachin"));//false
	    System.out.println(!(passWord=="Sachin123"));//false
		 
	    //Unary operators
	    int v3=5;
	    System.out.println(++v3);//5
	    System.out.println(v3);//6
	    System.out.println(++v3);//7
	    int v4=6;
	    System.out.println(v4--);//6
	    System.out.println(--v4);//4
	    
	    //Ternary opertors ?:
	    //variable_name=condition?exp1:exp2
	    int c1=45,d1=25;
	    String s1=c1<d1?"c1 is greater":"d1 is greater";
	    System.out.println(s1);
	    
	   
	   	
	    
	    
	    
	    
	    
	    

		
		
	}

}
