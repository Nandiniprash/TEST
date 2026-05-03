package DDTByexcelFile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestExecution3 {
	
	@Test(enabled=false)
	public void Swiggy()
	{
		WebDriver driver = new ChromeDriver();
		System.out.println("Swiggy launched");
		driver.quit();
	}
	
	@Test
	public void Zomato()
	{
		WebDriver driver = new ChromeDriver();
		System.out.println("Zomato launched");
		driver.quit();
	}
	
	@Test
	public void Ajio()
	{
		System.out.println("Ajio launched");
	}
	
	@Test
	public void Amazon()
	{
		System.out.println("Amazon launched");
	}

}
