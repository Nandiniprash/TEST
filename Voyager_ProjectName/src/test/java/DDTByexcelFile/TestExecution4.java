package DDTByexcelFile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestExecution4 {
	
	@Test
	public void Swiggy()
	{
		int a=10;
		int b=5;
		WebDriver driver = new ChromeDriver();
		System.out.println("Swiggy launched");
		driver.quit();
		Assert.assertEquals(a, b);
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
	
	@Test(dependsOnMethods="Swiggy")
	public void Amazon()
	{
		System.out.println("Amazon launched");
	}

}
