package DDTByexcelFile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestngPractise {
	
	@Test(groups= {"SmokeTest"})
	public void testcase1()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		System.out.println("Navigated to FB");
		driver.quit();
	}
	
	@Test(groups= {"RegressionTest"})
	public void testcase2()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		System.out.println("Navigated to Insta");
		driver.quit();
		
	}

}
