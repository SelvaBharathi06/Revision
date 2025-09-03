package SelvaBharathi.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SelvaBharathi.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.OrdersPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{

	String productName = "ADIDAS ORIGINAL";
	
	@Test(dataProvider = "getData",groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException
	{
		ProductCatalogue productCatalogue= landingpage.loginApplication(input.get("email"),input.get("password"));
		
		//List<WebElement>products=productCatalogue.getProductList();
		//WebElement prod = productCatalogue.getProductByName(input.get("productName"));
		//productCatalogue.addProductToCart(prod);
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.verifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage= cartPage.goToCheckout();
		checkOutPage.selectCountry();
		ConfirmationPage confirmationPage=checkOutPage.submitOrder();
		String confirmMessage=confirmationPage.verifyConfirmationMessage();
		Assert.assertEquals(confirmMessage, "THANKYOU FOR THE ORDER.");
		
		}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() throws IOException
	{
		ProductCatalogue productCatalogue= landingpage.loginApplication("selvabharathi1045@gmail.com","MfAv@j22");
		OrdersPage ordersPage=productCatalogue.goToOrdersPage();
		Boolean order=ordersPage.verifyOrderDisplay(productName);
		Assert.assertTrue(order);
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String, String>>data =getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		Object [][] map = {{data.get(0)},{data.get(1)}};
		return map;
	}
}	
	//Object[][] dataProvider = {{"selvabharathi1045@gmail.com","MfAv@j22","ADIDAS ORIGINAL"},{"selvabharathi0607@gmail.com","MfAv@j23","ZARA COAT 3"}};
	//return dataProvider;
	
	/*HashMap<String,String> map = new HashMap<String,String>();
	map.put("email", "selvabharathi1045@gmail.com");
	map.put("password","MfAv@j22");
	map.put("productName","ADIDAS ORIGINAL");
	
	HashMap<String,String> map1 = new HashMap<String,String>();
	map1.put("email", "selvabharathi0607@gmail.com");
	map1.put("password","MfAv@j23");
	map1.put("productName","ZARA COAT 3");
	
	Object [][] data = {{map},{map1}};
	return data;*/
	



