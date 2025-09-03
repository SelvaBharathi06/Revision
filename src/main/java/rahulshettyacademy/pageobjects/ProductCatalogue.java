package rahulshettyacademy.pageobjects;


import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);	
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}

	//PageFactory Design pattern
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	//driver.findElement(By.cssSelector(".ng-animating"))
	@FindBy(css=".ng-animating")
	WebElement spinner;
	

	
	By productsBy = By.cssSelector(".mb-3");
	By toastBy = By.id("toast-container");
	
	
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String productName)
	{
		products =  getProductList();
		WebElement prod = products.stream().filter(product->product.findElement(By.xpath("//div/div/h5/b"))
				.getText().contains(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName)
	{
		WebElement prod	=getProductByName(productName);
		
		prod.findElement(By.cssSelector(".w-10")).click();	
		waitForElementToAppear(toastBy);
		waitforElementToDisappear(spinner);	
	}
	
	
	
	
}
