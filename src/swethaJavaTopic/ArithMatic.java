package swethaJavaTopic;

public class ArithMatic {

	// + , - , * , / , %

	public static void main(String[] args){

		int a = 4, b=5, c=10;
		System.out.println("a= 4, b=5, c=10");
		System.out.println("a+b = " + (a+b));
		System.out.println("c-b = " + (c-b));
		System.out.println("b%a = " + (b%a));
		System.out.println("a+b+c = " + (a+b+c));
		System.out.println("(a+b+c)/3 = " +(a+b+c)/3);
		System.out.println();
		
		System.out.println("Area of a Rectangle");
		int length=25, breadth=10;
		System.out.println("length=25, breadth=10");
		System.out.println("length*breadth =" + (length*breadth));
		System.out.println();
		
		System.out.println("Total price of 2 products");
		System.out.println("rice=580,sugar=791");
		int rice=580,sugar=791;
		System.out.println("product1 + product2 = "+ (rice+sugar));
		System.out.println();
		
		System.out.println("Chocolate for each students");
		System.out.println("Student=10,  Chocolate=20");
		int stu=10, choco=20;
		System.out.println("Chocolate/Student = " + (choco/stu));
	}
	
}
