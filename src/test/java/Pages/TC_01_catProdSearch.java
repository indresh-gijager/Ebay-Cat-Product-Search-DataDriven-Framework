package Pages;

import org.testng.annotations.Test;

import DriverFactory.TestBase2;
import POM.EbayHome;

public class TC_01_catProdSearch extends TestBase2
{
	@Test
	public void prodSearch()
	{
		EbayHome obj=new EbayHome();
		obj.catProdSearch("Books", "Java");

	}
}
