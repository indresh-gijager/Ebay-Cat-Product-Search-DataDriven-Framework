package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import DriverFactory.TestBase;

public class AmazonHome extends TestBase
{

	// Listing The Locators Here

	By catSearch=By.id(por.getProperty("catSearch_id"));
	By txtSearch=By.id(por.getProperty("txtSearch_id"));
	By btnSearch=By.id(por.getProperty("btnSearch_id"));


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
