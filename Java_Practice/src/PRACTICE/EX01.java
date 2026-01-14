package PRACTICE;

public class EX01 {

	public static void main(String[] args) {
	
	     //Composite Number in a Range
		
		
		     for (int n = 1; n <=20; n++) {
				int count=0;
				for (int i = 1; i <=n; i++) {
					if (n%i==0) {
						//System.out.println(i+" ");
						count++;
					}
				}
				if (count>2) {
					
				System.out.println(n);
			}
		
		
		
		     }
	}

}
