package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import DriverFactory.TestBase2;

public class EbayHome extends TestBase2
{
	// Listing The Locators Here

	By catSearch=By.id(por2.getProperty("catSearch_id"));
	By txtSearch=By.id(por2.getProperty("txtSearch_id"));
	By btnSearch=By.id(por2.getProperty("btnSearch_id"));


	public void catProdSearch(String Cat ,String Product)
	{
		//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(6));
		//		WebElement dd=wait.until(ExpectedConditions.visibilityOfElementLocated(catSearch));

		WebElement dd=driver.findElement(catSearch);
		Select s1=new Select(dd);
		s1.selectByVisibleText(Cat);

		WebElement txt=driver.findElement(txtSearch);
		txt.clear();
		txt.sendKeys(Product);

		driver.findElement(btnSearch).click();

	}

}
