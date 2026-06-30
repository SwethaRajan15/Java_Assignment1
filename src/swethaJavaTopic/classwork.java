package swethaJavaTopic;

public class classwork {
	
	public static void main(String[] args) {
		//print num from 1 to 10 and skip 5
	
		for(int i=1;i<=10;i++) {
			if(i==6) {
				break;
			}
			System.out.println(i);
			
			
		}
		System.out.println();
		//from 1 to 15	
		for (int a=1;a<=15;a++) {
			if(a%3==0) {
				continue;
				
			}
			// stop at 13
		if(a==14)
		{
		
			break;
		}
			
		System.out.print(a+ " ");	
			
			
	
		}

	}


}
