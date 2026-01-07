package DriverFactory;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;

public class TestBase2
{
	public static WebDriver driver;

	public static Properties pconfig2=new Properties();
	public static Properties por2=new Properties();

	public static FileInputStream fis=null;

	@BeforeSuite
	public void startsUp() throws Exception
	{
		fis=new FileInputStream(".\\src\\test\\resources\\Properties\\config2.properties");
		pconfig2.load(fis);
		fis=new FileInputStream(".\\src\\test\\resources\\Properties\\or2.properties");
		por2.load(fis);

		String bname=pconfig2.getProperty("browser");

		if(bname.equalsIgnoreCase("chrome"))
			driver=new ChromeDriver();
		else if(bname.equalsIgnoreCase("firefox"))
			driver=new FirefoxDriver();
		else if(bname.equalsIgnoreCase("edge"))
			driver=new EdgeDriver();


		driver.get(pconfig2.getProperty("url"));

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


	}

	@AfterSuite
	public void closeUp()
	{

	}

}
