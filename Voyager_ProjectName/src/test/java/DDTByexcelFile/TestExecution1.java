package DDTByexcelFile;

import org.testng.annotations.Test;

public class TestExecution1 {
	
	@Test(invocationCount=2)
	public void Swiggy()
	{
		System.out.println("Swiggy launched");
	}
	
	@Test(invocationCount=0)
	public void Zomato()
	{
		System.out.println("Zomato launched");
	}
	
	@Test
	public void Ajio()
	{
		System.out.println("Ajio launched");
	}
	
	@Test(invocationCount=3)
	public void Amazon()
	{
		System.out.println("Amazon launched");
	}


}
