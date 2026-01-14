package Window_Handling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EX01 {

	public static void main(String[] args) {
		
		              WebDriver driver= new ChromeDriver();
		              driver.get("https://the-internet.herokuapp.com/frames");
		              driver.manage().window().maximize();
		              driver.findElement(By.xpath("//a[text()=\"Nested Frames\"]")).click();
		             WebElement topframe = driver.findElement(By.xpath("//frame[@name=\"frame-top\"]"));
		              driver.switchTo().frame(topframe);
		              WebElement leftframe = driver.findElement(By.xpath("//frame[@name=\"frame-left\"]"));
		              driver.switchTo().frame(leftframe);
		             // driver.switchTo().parentFrame();
                     String text = driver.findElement(By.xpath("//body[contains(text(),\"LEFT\")]")).getText();
		              System.out.println(text);
		              driver.switchTo().parentFrame();
		              WebElement MIDDLE = driver.findElement(By.xpath("//frame[@name=\"frame-middle\"]"));
		              driver.switchTo().frame(MIDDLE);
		              String text01 = driver.findElement(By.xpath("//div[contains(text(),\"MIDDLE\")]")).getText();
		              System.out.println(text01);
		              driver.switchTo().parentFrame();
		              driver.switchTo().defaultContent();
		              WebElement BOTTOM = driver.findElement(By.xpath("//frame[@name=\"frame-bottom\"]"));
		              driver.switchTo().frame(BOTTOM);
		              String text02 = driver.findElement(By.xpath("//body[contains(text(),\"BOTTOM\")]")).getText();
		              System.out.println(text02);
	}

}
