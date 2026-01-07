package Pages;

import org.testng.annotations.Test;

import DriverFactory.TestBase2;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;

public class EbaySearch extends TestBase2
{
	@Test(dataProvider = "eSearch")
	public void pSearch(String Cat, String Product)
	{
		WebElement dd=driver.findElement(By.id(por2.getProperty("catSearch_id")));
		Select s1=new Select(dd);
		s1.selectByVisibleText(Cat);

		WebElement txt=driver.findElement(By.id(por2.getProperty("txtSearch_id")));
		txt.clear();
		txt.sendKeys(Product);

		driver.findElement(By.id(por2.getProperty("btnSearch_id"))).click();
	}

	@DataProvider
	public Object[][] eSearch()throws Exception
	{
		Object mydata[][]=null;

		XSSFWorkbook wb=new XSSFWorkbook(".\\src\\test\\resources\\Excel\\Prod.xlsx");;
		XSSFSheet ws=wb.getSheet("Sheet1");

		int rows=ws.getPhysicalNumberOfRows();

		mydata=new Object[rows-1][2];

		for(int i=1; i<rows; i++)
		{
			mydata[i-1][0]=ws.getRow(i).getCell(0).getStringCellValue();
			mydata[i-1][1]=ws.getRow(i).getCell(1).getStringCellValue();
		}

		return mydata;

	}
}
