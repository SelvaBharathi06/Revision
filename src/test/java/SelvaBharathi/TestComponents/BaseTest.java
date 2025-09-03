package SelvaBharathi.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landingpage;

	public WebDriver initializeDriver() throws IOException
	{
		//properties class
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\resources\\GlobalData.properties");
		prop.load(fis);
		String propertyName = prop.getProperty("browser");
		
		
		if(propertyName.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver(); 
		}
		
		else if(propertyName.equalsIgnoreCase("Firefox"))
		{
			//firefox
		}
		
		else if(propertyName.equalsIgnoreCase("Edge"))
		{
			//edge
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		return driver;
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		
		String jsonContent = FileUtils.readFileToString(new File(filePath));
	
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> map= mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		return map;
	}
	
	public String getScreenshot(String testcasename, WebDriver driver) throws IOException
	{
		TakesScreenshot ts =  (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//resources//"+testcasename+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//resources//"+testcasename+".png";
	}
	
	@BeforeMethod
	public LandingPage launchApplication() throws IOException
	{
		driver=initializeDriver();
		//next i need to go on landing page 
		landingpage = new LandingPage(driver); 
		landingpage.goTo();
		return landingpage;
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.close();
	}
}
