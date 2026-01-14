package Handling_Cookies;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex01 {

	public static void main(String[] args) {
		
		                 WebDriver driver= new ChromeDriver();
		                 
		                 driver.get("https://www.facebook.com");
		                 
		                 driver.manage().window().maximize();
		                 
		                 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		                 
		              
		                   Set<Cookie> cookie = driver.manage().getCookies();
		                   
		                   for (Cookie cookie2 : cookie) {
		                	   
		                	   System.out.println("CookiesName :"+cookie2.getName()+
		                			   "\t"+"Value ="+cookie2.getValue());
							
						}
		                   driver.manage().deleteAllCookies();
		                   if (driver.manage().getCookies().isEmpty()) {
							System.out.println("The Cookies are Deleted");
						     } 
		                   else {
		                	   System.out.println("The Cookies are not Deleted");
						}
	}

}
