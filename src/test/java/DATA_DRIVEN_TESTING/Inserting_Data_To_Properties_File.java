package DATA_DRIVEN_TESTING;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Inserting_Data_To_Properties_File {

	public static void main(String[] args) throws Throwable {
	
		
		
		                       Properties pro = new Properties();
		                       pro.setProperty("USERNAME", "standard_user");
		                       pro.setProperty("PASSWORD", "secret_sauce");
		                       pro.setProperty("URL", "https://www.saucedemo.com/v1/");
		                       
		            FileOutputStream file = new FileOutputStream("./src/test/resources/sAUCEDEMO.properties");
		            pro.store(file, "Common_Data");
		            System.out.println("Data Written Successfully");
		            
		            WebDriver driver = new ChromeDriver();
		                   FileInputStream fole = new FileInputStream("./src/test/resources/sAUCEDEMO.properties");
		                   
		                               Properties pro1 = new Properties();
		                               pro1.load(fole);
		                               
		                              String URL = pro1.getProperty("URL");
		                              String USERNAME = pro1.getProperty("USERNAME");
		                              String PASSWORD = pro1.getProperty("PASSWORD");
		                              
		                              
		                                  
		                              
		                                    driver.get(URL);
		                                    driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		                                    driver.findElement(By.id("password")).sendKeys(PASSWORD);
		                                    driver.findElement(By.id("login-button")).click();
		                                    
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		                    

	}

}
