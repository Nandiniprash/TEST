package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="small-searchterms")
	private WebElement searchStore; 
	
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement submitBtn;
	
	public WebElement getSearchStore() {
		return searchStore;
	}

	public WebElement getSubmitBtn() {
		return submitBtn;
	}
	
	
	
	

}
