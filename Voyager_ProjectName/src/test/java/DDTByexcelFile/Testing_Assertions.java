package DDTByexcelFile;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Testing_Assertions {
	
	@Test
	public void Swiggy()
	{
		int a=10;
		int b=5;
		Assert.assertEquals(a, b);
		
	}
	
	@Test
	public void Swiggy1()
	{
		String a = "Selenium";
		String b = "null";
		
		SoftAssert sa = new SoftAssert();
		sa.assertNull(b);
		System.out.println("SoftAsser is working successfully");
		
	}

}
