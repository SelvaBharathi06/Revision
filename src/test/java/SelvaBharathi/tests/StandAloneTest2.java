package SelvaBharathi.tests;

import java.time.Duration;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import rahulshettyacademy.pageobjects.LandingPage;

public class StandAloneTest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		String productName = "IPHONE 13 PRO";
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("selvabharathi1045@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("MfAv@j22");
		driver.findElement(By.id("login")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement>products = driver.findElements(By.cssSelector(".offset-sm-1"));
		WebElement prod = products.stream().filter(product->product.findElement(By.xpath("//div/div/h5/b"))
				.getText().contains(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".w-10")).click();	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.xpath("//ul/li[4]//button[@class='btn btn-custom']")).click();
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().contains(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".list-group")));
		List<WebElement>countryNames = driver.findElements(By.cssSelector(".list-group-item"));
		WebElement country = countryNames.stream().filter(s->s.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		country.click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		String confirmMessage = driver.findElement(By.className("hero-primary")).getText();
		Assert.assertEquals("THANKYOU FOR THE ORDER.", confirmMessage);
	}

}
