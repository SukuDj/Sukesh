package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_GenricUtility.BaseTest;
import Com.DemoWebShop_POM.Book_Page;
import Com.DemoWebShop_POM.CheckOut_Page;
import Com.DemoWebShop_POM.ShoppingCart_Page;

public class TC_003_User_Is_Able_To_Place_Order_Address_Or_Not_Test extends BaseTest {
	
	@Test
	public void placeOrder() throws IOException {
		homePage.getSearchTextField().sendKeys(fileutil.readDataFromPropertyFile("productName"));
		homePage.getSearchBtn().click();
		
		Book_Page bookPage = new Book_Page(driver);
		webdriverUtil.javaScriptClick(driver, bookPage.getAddToCartBtn());
		bookPage.getShoppingCartButton().click();
		
		ShoppingCart_Page cartPage = new ShoppingCart_Page(driver);
		cartPage.getTermsofservicecheckbox().click();
		cartPage.getCheckoutBtn().click();
		
		CheckOut_Page checkOut_Page = new CheckOut_Page(driver);
		checkOut_Page.getContinueBtn().get(0).click();
		checkOut_Page.getContinueBtn().get(1).click();
		checkOut_Page.getContinueBtn().get(2).click();
		checkOut_Page.getContinueBtn().get(3).click();
		checkOut_Page.getContinueBtn().get(4).click();
		checkOut_Page.getConfirmBtn().click();
		checkOut_Page.getOrderDetailsLink().click();
	}

}
