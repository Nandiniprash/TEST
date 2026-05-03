package DDTByexcelFile;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithCookies {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.youtube.com/");
		Set<Cookie> cookies = driver.manage().getCookies();
		for(Cookie ck:cookies)
		{
			System.out.println(ck.getName()+" "+ck.getExpiry());
		}
		driver.quit();

	}

}
