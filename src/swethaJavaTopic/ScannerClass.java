package swethaJavaTopic;

import java.util.Scanner;

import javax.print.attribute.SetOfIntegerSyntax;

public class ScannerClass {
	public static void main(String[] args) {
		
	//syntax
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter name :" );
	String name=sc.nextLine();
	
System.out.println("year of passed out");
int a=sc.nextInt();

System.out.println("Enter initial");
char c=sc.next().charAt(0);

System.out.println(name);
System.out.println(a);
System.out.println(c);

	}
	
	
}
