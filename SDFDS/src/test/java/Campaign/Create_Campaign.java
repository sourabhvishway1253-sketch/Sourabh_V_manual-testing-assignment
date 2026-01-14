package Campaign;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Generic_Utility.Excel_Utility;
import Generic_Utility.File_utility;
import Generic_Utility.Java_Utility;
import Generic_Utility.Webdriver_utility;

public class Create_Campaign {

	public static void main(String[] args) throws Throwable {
		//Sourabh
		//Gopalganjgit add .
		
		//Push Sagar
		WebDriver  driver=new ChromeDriver();
		
		            Java_Utility juti = new Java_Utility();
		            Webdriver_utility wuti = new Webdriver_utility();
		            Excel_Utility exceluti = new Excel_Utility();
		                   File_utility futi = new File_utility();
		                  String URL = futi.getKeyandValueData("URL");
		                 String USERNAME = futi.getKeyandValueData("USERNAME"); 
		                 String PASSWORD = futi.getKeyandValueData("PASSWORD");
        
		                 wuti.ImpicitWait(driver);
        
       
    driver.get(URL);
    wuti.WindowMaximize(driver);
    driver.findElement(By.name("user_name")).sendKeys(USERNAME);
    driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
    driver.findElement(By.id("submitButton")).click();
    
    
   WebElement more = driver.findElement(By.xpath("//a[text()=\"More\"]"));
   
                   Actions act = new Actions(driver);
                   
                   act.moveToElement(more).perform();
                   
                   driver.findElement(By.xpath("//a[text()=\"Campaigns\"]")).click();
                   
                   driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
                   
                   

                   
                   int rannum = juti.getrandomNum();
                   
                   
                  String CampName= exceluti.getExcelData("Campaign", 0, 0)+rannum;
                   

                          driver.findElement(By.name("campaignname")).sendKeys(CampName);
                          
                          driver.findElement(By.xpath("//input[@title=\"Save [Alt+S]\"]")).click();
                          
                     String actdata = driver.findElement(By.id("dtlview_Campaign Name")).getText();
                         
                       if (actdata.contains(CampName)) {
							System.out.println("Organization name is created");
						} else {
                          System.out.println("Organization name is not created");
						}
                           
                            driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]")).click();
                            
                           driver.findElement(By.xpath("//a[text()=\"Sign Out\"]")).click();
         
                          
                          
                     
                   

	}

}
