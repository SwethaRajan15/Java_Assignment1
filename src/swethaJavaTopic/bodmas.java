package swethaJavaTopic;

public class bodmas {

		
	public static void main(String[] args) {
		
		int a=1;
		int b=2;
		int c=3;
	
		System.out.println(a+b);
		System.out.println(c*b);
	//a=b;
		
				System.out.println(a+c-b*(a+b)-(b*c));
		System.out.println(a/b);
		System.out.println(a%b);
		
		//positive or negative
		
		int ab = -8;
		String result = (ab>=0)?"positive":"negative";
		System.out.println(result);
		System.out.println();
		
		
		//if we want true or false ==> boolean
		
		boolean hallticket=true, idcard=false;
		System.out.println(hallticket||idcard);
		
		//String condition as follows
		//if we want the condition like 
		//==>match,not match
		//==>allowed,not allowed 
		
		boolean hallticket1=true, idcard1=false;
		String result1 = (hallticket1||idcard1) ? "allowed": "not allowed";
		System.out.println(result1);
		
		
		
		
		
		
		
	}
}
