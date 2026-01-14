package Window_Handling;


import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_HandlingBy_Title {

	public static void main(String[] args) {
		
		                    WebDriver driver= new ChromeDriver();
		                    driver.get("https://www.youtube.com/");
		                    driver.manage().window().maximize();
		                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		                    
		                    WebElement search = driver.findElement(By.name("search_query"));
		                    search.sendKeys("Aawara Banjara");
		                    search.submit();
		                    
		                          Set<String> AllIds = driver.getWindowHandles();
		                          System.out.println(AllIds);
		                    
		                          for (String id : AllIds) {
									  driver.switchTo().window(id);
									  @Nullable
									String title = driver.getTitle();
									  System.out.println(title);
									  if (title.contains("Aawaara Angaara (Full Video): Tere Ishk Mein | Dhanush, Kriti | AR Rahman,Faheem|Aanand LR|Bhushan K")) {
										break;
									}
								}
		                   driver.findElement(By.xpath("//a[contains(text(),\"Aawaara Angaara (Full Video): Tere Ishk Mein | Dhanush, Kriti | AR Rahman,Faheem|Aanand LR|Bhushan K\")]")).click();

	}

}
