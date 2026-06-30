package swethaJavaTopic;

public class Relational {
	//(==, !=,<,>, <=,>=)
	public static void equal() {
		System.out.println("two numbers are equal");
		System.out.println("a=5,b=5");
		int a=5,b=5;
		System.out.println("a=b = "+(a==b));	
	}
	public static void notequal() {
		System.out.println("two numbers are not equal");
		System.out.println("a=5,b=10");
		int a=5,b=10;
		System.out.println("a=b = "+ (a==b));	
	}
	public static void greaterandless() {
		System.out.println("one number is greater than another");
		System.out.println("a=5,b=10");
		int a=5,b=10;
		System.out.println("b>a = "+ (b>a));
		System.out.println("one number less than another");
		System.out.println("a<b = "+ (a<b));
	}
	public static void vote() {
		System.out.println("student is eligble to vote(>=18)");
		System.out.println("Age1=21,Age2=17");
		int age1=21,age2=17;
		System.out.println("age1>=18 = "+ (age1>=18));	
		System.out.println("age2>=18 = "+ (age2>=18));
	}
	public static void mark() {
		System.out.println("marks are greater than 35");
		System.out.println("M1=94,M2=35,M3=36");
		int M1=94,M2=35,M3=36;
		System.out.println("M1>35 "+ (M1>35));
		System.out.println("M2>35 "+ (M2>35));
		System.out.println("M3>35 "+ (M3>35));	
	}
	public static void greaterlessequal() {
		System.out.println("less than or equal to 100");
		System.out.println("M1=45,M2=75,M3=150");
		int M1=45,M2=100,M3=150;
		System.out.println("M1>=100 "+ (M1>=100));
		System.out.println("M2>=100 "+ (M2>=100));
		System.out.println("M3>=100 "+ (M3>=100));	
		System.out.println("less than or equal to 50");
		System.out.println("M1<=50 "+ (M1<=50));
		System.out.println("M2<=50 "+ (M2<=50));
		System.out.println("M3<=50 "+ (M3<=50));	
	}
	public static void password() {
		System.out.println("password matches the stored password");
		System.out.println("stored password = swetha");
		String sp="swetha";
		String result =(sp==sp)?"match":"not match";
		System.out.println(result);
		System.out.println("Entered password = xyzabc");
		String ep="xyzabc";
		String result2 =(ep==sp)?"match":"not match";
		System.out.println(result2);
	}
	public static void greater150() {
		System.out.println("persons height is greater than 150cm");
		System.out.println("p1=148,p2=160,p3=180");
		int p1=148,p2=160,p3=180;
		System.out.println("p1>150 = "+ (p1>150));
		System.out.println("p2>150 = "+ (p2>150));
		System.out.println("p3>150 = "+ (p3>150));
	}
	
	public static void main(String[]args){
		//persons height is greater than 150cm
		equal();
		System.out.println();
		notequal();
		System.out.println();
		greaterandless();
		System.out.println();
		vote();
		System.out.println();
		mark();
		System.out.println();
		greaterlessequal();
		System.out.println();
		password();
		System.out.println();
		greater150();
	}
	
	

}
