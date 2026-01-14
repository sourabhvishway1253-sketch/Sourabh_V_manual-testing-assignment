package String;

import java.util.Arrays;

public class Ex001 {

	public static void main(String[] args) {
		
		    String s="Welcome@123";
		    int v=0; int c=0; int d=0; int sp=0;
		    for (int i = 0; i < s.length(); i++) {
				
				char ch=s.charAt(i);
				
				if (ch=='a' ||ch=='e'|| ch=='i'||ch=='o'||ch=='u') {
				      v++;
				} 
				else if (ch>='a' && ch<='z') {
					c++;
				}
				else if (ch>='0' && ch<='9') {
					d++;
				}
				
				else
				{
                  sp++;
				}
				
				
				
				System.out.println("Vowels :"+v);
				System.out.println("Consonents :"+c);
				System.out.println("Digits :"+d);
				System.out.println("Special Digit :"+sp);
			}
		
		
		}
		
	
		
		
		
		

	

}
