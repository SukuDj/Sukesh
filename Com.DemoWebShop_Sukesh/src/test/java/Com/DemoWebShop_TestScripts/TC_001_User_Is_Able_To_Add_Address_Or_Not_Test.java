package Com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_GenricUtility.BaseTest;
import Com.DemoWebShop_POM.Addresses_Page;
import Com.DemoWebShop_POM.NewAddress_Page;

public class TC_001_User_Is_Able_To_Add_Address_Or_Not_Test extends BaseTest {
	
	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {
		System.out.println("Add Address Script");
		webdriverUtil.javaScriptClick(driver, homePage.getAddressesBtn());
		
		Addresses_Page addressesPage = new Addresses_Page(driver);
		webdriverUtil.javaScriptClick(driver, addressesPage.getAddNewBtn());
		
		NewAddress_Page addAddressPage = new NewAddress_Page(driver);
		addAddressPage.getFirstNameTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 0));
		addAddressPage.getLastNameTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 1));
		addAddressPage.getEmailTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 2));
		
		webdriverUtil.selectByVisibleText(addAddressPage.getCountryDropDown(),
				fileutil.readDataFromExcelFile("Sheet1", 1, 3));
		
		addAddressPage.getCityTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 4));
		addAddressPage.getAddress1TextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 5));
		addAddressPage.getZipCodeTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 6));
		addAddressPage.getPhoneNumberTextField().sendKeys(fileutil.readDataFromExcelFile("sheet1", 1, 7));
		addAddressPage.getSaveButton().click();
		
		Thread.sleep(3000);
		webdriverUtil.captureWebPageScreenshot(driver);
	}
}
