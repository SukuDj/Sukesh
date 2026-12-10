package Com.DemoWebShop_GenricUtility;

public interface FrameWorkConstants {
	
	JavaUtility javaUtil = new JavaUtility();
	
	static String propertyFilePath = "./src/test/resources/testData/data.properties";
	
	static String excelFilePath = "./src/test/resources/testData/addressData.xlsx";
	
	static String screenshotPath = "./screenshots/" + javaUtil.localDateAndTime() + ".png";
	
	static String reportsPath = "./reports/" + javaUtil.localDateAndTime() + ".html";
	
	
}
