package Pages;

import org.testng.annotations.Test;

import DriverFactory.TestBase;
import POM.AmazonHome;

public class TC_01_Amazon_catProdSearch extends TestBase
{
	@Test
	public void pSearch()
	{
		AmazonHome o1=new AmazonHome();
		o1.catProdSearch("Books", "Java");
	}
}
