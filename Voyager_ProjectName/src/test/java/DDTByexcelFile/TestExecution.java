package DDTByexcelFile;

import org.testng.annotations.Test;

public class TestExecution {
	
	@Test(priority=1)
	public void Swiggy()
	{
		System.out.println("Swiggy launched");
	}
	
	@Test
	public void Zomato()
	{
		System.out.println("Zomato launched");
	}
	
	@Test
	public void Ajio()
	{
		System.out.println("Ajio launched");
	}
	
	@Test(priority=3)
	public void Amazon()
	{
		System.out.println("Amazon launched");
	}

}
