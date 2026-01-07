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
import org.testng.annotations.AfterSuite;

public class TestBase
{
	// Creating the Static Driver Variable
	public static WebDriver driver;

	// Reading The Store The Properties Files From The Folder Store In The Pconfig
	public static Properties pconfig=new Properties();
	public static Properties por=new Properties();

	// Creating the Object  Reads The Values From The Properties Files 
	public static FileInputStream fis=null;

	@BeforeSuite
	public void openBrowser() throws Exception
	{
		fis =new FileInputStream(".\\src\\test\\resources\\Properties\\config.properties");
		pconfig.load(fis);
		fis=new FileInputStream(".\\src\\test\\resources\\Properties\\or.properties");
		por.load(fis);

		String bname=pconfig.getProperty("browser");

		if(bname.equalsIgnoreCase("chrome"))
			driver=new ChromeDriver();
		else if(bname.equalsIgnoreCase("firefox"))
			driver=new FirefoxDriver();
		else if(bname.equalsIgnoreCase("edge"))
			driver=new EdgeDriver();

		driver.manage().window().maximize();


		driver.get(pconfig.getProperty("url"));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@AfterSuite
	public void closeBrowser() 
	{
	}

}
