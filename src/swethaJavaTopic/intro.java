package swethaJavaTopic;

public class intro {
	
	public void add() {
		
		int a=5;
		int b=10;
		int c=a+b;
		System.out.println(c);
		data();
	}
public static void data() {
	System.out.println("Mathematics");
	
}
	public void name() {
		System.out.println("swetha");
		data();
System.out.println();
	}
	
public void switchcase() {		
		//switch case
		String menu="dosa";
		switch (menu) {
		case "dosa":
			System.out.println("dosa is available");
			break;
		case "idly":
			System.out.println("idly is available");
			break;
		default:
			System.out.println("Not available");
		}			
		
	}
public void days() {
	int days=7;
	switch (days) {
	case(1):
		System.out.println("It is Monday");
	break;
	case(2):
		System.out.println("It is Tuesday");
	break;
	case(3):
		System.out.println("It is Wednesday");
	break;
	case(4):
		System.out.println("It is Thursday");
	break;
	case(5):
		System.out.println("It is Friday");
	break;
	case(6):
		System.out.println("It is Satruday");
	break;
	case(7):
		System.out.println("It is Sunday");
	break;
	default:
		System.out.println("Data not valid");
		
	}
	
}
	public static void main(String[] args) {
	
		System.out.println("Hello");
		
		System.out.println("Axess");
		
		System.out.println(55);
		
		System.out.println(12+8);
			
//classname objname = new classname
	intro obj=new intro();
	obj.add();
	obj.name();
	
	//for loop
	String name = "Swetha";
	for(int i=1;i<=10;i++) {
		System.out.println(name);
		}
	int n1=3;
	for(int i=1;i<=10;i++) {
		System.out.println(i + "*" +n1 +"=" +(n1*i));
	// 1 * 3 = 3
	}
	
	String name1="Shivaa";
	for(int i=1;i<=5;i++) {
		System.out.println(name1);
		
		}
	
	int n2=5;
	for(int i=10;i>=1;i--) 
		System.out.println(i +"*"+n2 +"=" + (i*n2));
	System.out.println();
	
			
	//classname objname = new classname
	intro objname = new intro();
	objname.switchcase();
	System.out.println();
	
	//classname objname = new classname
	//intro obj=new intro();
	obj.days();
		
	}
	
	
}
