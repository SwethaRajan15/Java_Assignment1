package swethaJavaTopic;

public class Logical {
	//&&,||, ! 
	
	public static void andcondition() {
		System.out.println("condition &&");
		
		System.out.println(" >18 && >35");
		System.out.println("age1=19,mark1=80");
		int age1=19,mark1=80;
		System.out.println("(age1>18)&&(mark1>35) = "+ ((age1>18)&&(mark1>35)));
		System.out.println();
		System.out.println("age2=16,mark2=90");
		int age2=16,mark2=90;
		System.out.println("(age2>18)&&(mark2>35) = "+ ((age2>18)&&(mark2>35)));
		System.out.println();
		
		System.out.println(" >10 &&  <50");
		System.out.println("N1=19,N2=60,N3=49");
		int N1=19,N2=60,N3=49;
		System.out.println("(N1>10)&&(N1<50) = "+ ((N1>10)&&(N1<50)));
		System.out.println();
		System.out.println("(N2>10)&&(N2<50) = "+ ((N2>10)&&(N2<50)));
		System.out.println();
		System.out.println("(N3>10)&&(N3<50) = "+ ((N3>10)&&(N3<50)));
		System.out.println();
		
		System.out.println(" ID card && Hall Ticket");
		boolean idcard=true,hallticket=true;
		System.out.println("idcard=true,hallticket=true");
		System.out.println(idcard && hallticket);
		System.out.println();
		System.out.println("idcard=false,hallticket=true");
		boolean idcard1=false, hallticket1=true;
		System.out.println(idcard1 && hallticket1);
		System.out.println();
		
		System.out.println("positive and even");
		int a=5,b=6;
		System.out.println("a=5");
		String result=((a>0)&&((a%2)==0)) ? "positive and even":"condition failed";
		System.out.println("(a>0)&&((a%2)==0)");
		System.out.println(result);
		System.out.println();
		System.out.println("b=6");
		String result1=((b>0)&&((b%2)==0)) ? "positive and even":"condition failed";
		System.out.println("(b>0)&&((b%2)==0)");
		System.out.println(result1);
		
	}
	public static void orcondition() {
		System.out.println("condition ||");
		
		System.out.println("even number || divisible by 5");
		System.out.println("a=12");
		int a=12;
		String result=((a%2)==0 || (a%5)==0)?"true":"false";
		System.out.println("(a%2)==0 || (a%5)==0) = " + result);
		System.out.println();
		String result1=((a%2)==0 && (a%5)==0)?"true":"false";
		System.out.println("(a%2)==0 && (a%5)==0) = " + result1);
		System.out.println();
		
		System.out.println("Student || Teacher");
		boolean student=true, teacher=true;
		System.out.println("student=true, teacher=true");
		System.out.println("student||teacher = " + (student||teacher));
		System.out.println();
		boolean student1=true, teacher1=false;
		System.out.println("student1=true1, teacher1=false1");
		System.out.println("student1||teacher1 = " + (student1||teacher1));
		System.out.println();
		boolean student2=false, teacher2=false;
		System.out.println("student2=false, teacher2=false");
		System.out.println("(student2||teacher2) " + (student2||teacher2));
	}
	public static void password() {
	System.out.println("username && password");
	System.out.println("username=true, password=true");
	boolean username=true, password=true;
	String result=(username && password)?"correct":"incorrect";
	System.out.println(result);
		
	}
	public static void satorsun() {
		System.out.println("saturday or sunday");
		System.out.println("saturday=true, sunday=true");
		boolean saturday=true, sunday=true;
		System.out.println(saturday || sunday);
		System.out.println();
		System.out.println("satruday = false, sunday = true");
		boolean saturday1=false, sunday1=true;
		System.out.println(saturday1||sunday1);
		}
	public void nottrue() {
		System.out.println("Not True");
		boolean a=true;
		System.out.println("a=true");
		System.out.println("!a = "+!a);
		boolean b=false;
		System.out.println("b=false");
	System.out.println("!b = "+ !b);
	
	}
	public void ticketorpass() {
		
		boolean ticket=true, pass=true;
		System.out.println("ticket=true, pass=true");
		String result = (ticket||pass) ? "Allowed":"Not allowed";
		System.out.println("ticket||pass = "+ result );
		System.out.println();
		boolean ticket1=false, pass1=true;
		System.out.println("ticket1=false, pass1=true");
		String result1 = (ticket1||pass1) ? "Allowed":"Not allowed";
		System.out.println("ticket1||pass1 = "+ result );
		System.out.println();
		boolean ticket2=false, pass2=false;
		System.out.println("ticket2=false, pass2=false");
		String result2 = (ticket2||pass2) ? "Allowed":"Not allowed";
		System.out.println("ticket2||pass2 = "+ result2 );
		
		
	}
	public static void main(String[] args) {
		
		andcondition();
		System.out.println();
		orcondition();
		System.out.println();
		password();
		System.out.println();
		satorsun();
		System.out.println();
		//classname objname = new classname
		Logical objname = new Logical();
		objname.nottrue();
		System.out.println();
		//classname objname = new classname
		Logical obj=new Logical();
		obj.ticketorpass();
		
		
	}
	

}
