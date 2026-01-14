
package Pop_Up;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Calender_Pop_up {

	public static void main(String[] args) throws Throwable {
	               WebDriver  driver= new ChromeDriver();
	               driver.get("https://www.booking.com/");
	               driver.manage().window().maximize();
	               driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	               
	                        Actions act = new Actions(driver);
	                        act.moveByOffset(20, 50).click().perform();
	                        
	                        Thread.sleep(5000);
	                        
	                        driver.findElement(By.xpath("//span[text()=\"Flights\"]")).click();
	                        
	                        
                        driver.findElement(By.xpath("//span[text()=\"Travel dates\"]")).click();
                               
                            WebElement dated = driver.findElement(By.xpath("//h3[text()=\"January 2026\"]/ancestor::div[@class=\"Calendar-module__monthWrapper___7EziH\"]/descendant::span[@data-ui-name=\"calendar_cell_2026-01-08\"]"));
                            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                            wait.until(ExpectedConditions.elementToBeClickable(dated)).click();
//                        
	}

}
