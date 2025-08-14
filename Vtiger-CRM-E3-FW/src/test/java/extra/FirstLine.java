package extra;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import genericUtility.WebDriverUtility;

public class FirstLine {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.instagram.com/");
		
		String title=driver.getTitle();
		System.out.println(title);
		
		WebDriverUtility wb=new WebDriverUtility(driver);
		wb.takeFullPageScreenshot();
		//String url=driver.getCurrentUrl();
		//System.out.println(url);
		
		//String pageSource=driver.getPageSource();
		//System.out.println(pageSource);
		
	}
}
