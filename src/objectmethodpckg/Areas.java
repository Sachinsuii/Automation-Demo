package objectmethodpckg;

public class Areas {

	public static void main(String[] args) {
		Areas obj = new Areas();
		obj.triangle();
		obj.circle(5);
		System.out.println("Area of Square = "+obj.square());
		System.out.println("Area of Rectangle = "+obj.rectangle(20, 10));
		

	}
	public void triangle() {
		int b=10,h=15;
		double area=0.5*b*h;
		System.out.println("Area of triangle = "+area);
		
		
	}
	
	public void circle(int r) {
		double area = 3.14*r*r;
		System.out.println("Area of circle = "+area);
		
		
	}
	public int square() {
		int s=4;
		int area=s*s;
		return area;
	}
	
	public int rectangle(int l,int b) {
		int area=l*b;
		return area;
		
	}

}
