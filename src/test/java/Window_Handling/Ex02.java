package Window_Handling;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex02 {

	public static void main(String[] args) throws Throwable {
		
		           WebDriver driver=new ChromeDriver();
		           driver.get("https://demo.automationtesting.in/Windows.html");
		           driver.manage().window().maximize();
		           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		           driver.findElement(By.xpath("//a[text()=\"Open New Seperate Windows\"]")).click();
		           driver.findElement(By.xpath("//button[text()=\"click\"]")).click();
		           
		            Thread.sleep(5000);
		            
		               String MainId = driver.getWindowHandle();
		                System.out.println(MainId);
		                
		                   Set<String> AllIds = driver.getWindowHandles();
		                      System.out.println(AllIds);
		                      
		                      for (String Id : AllIds) {
								    if (!MainId.equals(Id)) {
										  driver.switchTo().window(Id);
										 driver.findElement(By.xpath("//a[contains(text(),\"Register now!\")]")).click();
									}
							}
		           
		            
		            

	}
}
