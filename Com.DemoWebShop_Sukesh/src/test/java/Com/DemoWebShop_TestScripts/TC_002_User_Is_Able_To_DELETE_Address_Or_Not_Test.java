package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_GenricUtility.BaseTest;
import Com.DemoWebShop_POM.Addresses_Page;

public class TC_002_User_Is_Able_To_DELETE_Address_Or_Not_Test extends BaseTest{
	
	@Test
	public void deleteAddress() throws InterruptedException, IOException {
		webdriverUtil.javaScriptClick(driver, homePage.getAddressBtn());
		
		Addresses_Page addressesPage = new Addresses_Page(driver);
		addressesPage.getDeleteBtn().get(0).click();
		
		webdriverUtil.javaScriptConfirmPopup(driver);
		Thread.sleep(3000);
		driver.navigate().refresh();
		
		webdriverUtil.captureWebPageScreenshot(driver);		
	}
}
