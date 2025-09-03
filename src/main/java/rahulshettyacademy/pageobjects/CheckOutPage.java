package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent  {
	WebDriver driver;

	public CheckOutPage(WebDriver driver)
	{
		super(driver);		
		this.driver = driver;
		PageFactory.initElements(driver, this);		
	}

	@FindBy(css="li[class='totalRow'] button")
	WebElement selectCountryEle;
	
	@FindBy(css="//div[@class='payment__shipping']//button[2]")
	WebElement selectIndia;
	
	@FindBy(css="div[class='actions'] a")
	WebElement placeOrder;
	
	By results = By.cssSelector(".list-group");
		
	public void selectCountry()
	{
		selectCountryEle.sendKeys("india");
		waitForElementToAppear(results);
		selectIndia.click();
		
	}
	
	public ConfirmationPage submitOrder()
	{
		placeOrder.click();
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		return confirmationPage;
	}
}
