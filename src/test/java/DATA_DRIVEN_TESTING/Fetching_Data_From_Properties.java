package DATA_DRIVEN_TESTING;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fetching_Data_From_Properties {
//Pulling back
	//PushTwo
	//Push Three
	public static void main(String[] args) throws Throwable {
		
		                       WebDriver  driver= new ChromeDriver();
	
		           FileInputStream file = new FileInputStream("./src/test/resources/sAUCEDEMO.properties");
		                 Properties pro = new Properties();
		                 pro.load(file);
		                 
		                 String URL = pro.getProperty("URL");
		                 String USERNAME = pro.getProperty("USERNAME");
		                 String PASSWORD = pro.getProperty("PASSWORD");
		                		 
		                		 driver.get(URL);
;		                   
		                   driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		                   driver.findElement(By.id("password")).sendKeys(PASSWORD);
		                   driver.findElement(By.id("login-button")).click();
		                   
		                   

	}

}
