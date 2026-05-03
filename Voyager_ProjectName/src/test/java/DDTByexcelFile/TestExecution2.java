package DDTByexcelFile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestExecution2 {
	
	@Test(invocationCount=6,threadPoolSize=2)
	public void Swiggy()
	{
		WebDriver driver = new ChromeDriver();
		System.out.println("Swiggy launched");
		driver.quit();
	}
	
	@Test(invocationCount=6,threadPoolSize=5)
	public void Zomato()
	{
		WebDriver driver = new ChromeDriver();
		System.out.println("Zomato launched");
		driver.quit();
	}
	
	@Test(invocationCount=6,threadPoolSize=7) //we shld give less than invocation count
	public void Ajio()
	{
		System.out.println("Ajio launched");
	}
	
	@Test(invocationCount=1)
	public void Amazon()
	{
		System.out.println("Amazon launched");
	}

}
