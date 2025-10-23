package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.Browser;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {

public static WebDriver driver;
public  Logger logger;   //Log4j
public Properties p;

	@Parameters({"os","browser"})
    @BeforeClass(groups={"Sanity","Regression","Master","DataDriven"})
	public void setup(String os ,String br) throws IOException, URISyntaxException
	{
		//loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		
		logger= LogManager.getLogger(this.getClass());
			
		
		//Grid setup
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			// we need to check os & browser which we are getting from xml file
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				capabilities.setPlatform(Platform.LINUX);
				
			}
			else if (os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
			
			//browser
			switch(br.toLowerCase())
			{
			case "chrome": capabilities.setBrowserName("chrome"); break;
			case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
			case "firefox": capabilities.setBrowserName("firefox"); break;
			default: System.out.println("No matching browser"); return; // we have added return statement to exit because if browser is invalid then we don't need to execute all other statements
			}
			
			//driver = new RemoteWebDriver(new URI("http://192.168.1.13:4444/wd/hub").toURL(),capabilities);
			driver = new RemoteWebDriver(new URI("http://localhost:4444/wd/hub").toURL(),capabilities);
			
		}
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		//local env
		switch(br.toLowerCase())
		{
		case "chrome": driver = new ChromeDriver(); break;
		case "firefox": driver = new FirefoxDriver(); break;
		case "edge": driver = new EdgeDriver(); break;
		default: System.out.println("Invalid browser.."); return; // we have added return statement to exit because if browser is invalid then we don't need to execute all other statements
		}
		}
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL"));  // reading url from config.properties file
		driver.manage().window().maximize();
	}

	@AfterClass(groups={"Sanity","Regression","Master","DataDriven"})
	public void tearDown()
	{
		
		driver.quit();
	}
	
	public String randomString()
	{
		String generatedString = RandomStringUtils.secure().nextAlphabetic(5); // Using secure random
		return generatedString;
	}
	public String randomAlphaNumeric()
	{
		String generatedStr = RandomStringUtils.secure().nextAlphanumeric(8);
		return generatedStr;
	}
	public String randomNumbers()
	{
		String num = RandomStringUtils.secure().nextNumeric(10);
		return num;
	}

	public String captureScreen(String tname) {    //tname is method name passed from ExtentReportManager class
		String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot =(TakesScreenshot) driver;
		File sourceFile =takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timestamp + ".png";
		
		File  targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}
	
}
