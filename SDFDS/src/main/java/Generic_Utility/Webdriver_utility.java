package Generic_Utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class Webdriver_utility {
	
	public void WindowMaximize(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	public void ImpicitWait(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void windowSwitch(WebDriver driver)
	{
		driver.switchTo().alert().accept();
		
	}
}
