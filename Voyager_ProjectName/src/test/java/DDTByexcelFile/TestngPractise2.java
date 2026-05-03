package DDTByexcelFile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestngPractise2 {
	
	@Test(groups= {"IntegrationTest"})
	public void testcase3()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		System.out.println("Navigated to Youtube");
		driver.quit();
	}
	@Test(groups= {"SystemTest"})
	public void testcase4()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		System.out.println("Navigated to Amazon");
		driver.quit();
	}

}
