package DDTByexcelFile;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import ObjectRepository.HomePage;

public class SearchTest {
	
	
	@Test
	public void searchProductTest()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		HomePage hp = new HomePage(driver);
		hp.getSearchStore().sendKeys("Mobiles");
		driver.navigate().refresh();
		hp.getSearchStore().sendKeys("Computers");
		hp.getSubmitBtn().click();
		driver.quit();
		
	}
	

}
