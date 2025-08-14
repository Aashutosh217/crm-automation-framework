package extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
		@Test(priority = 2)
		public void case1() {
			WebDriver driver=new ChromeDriver();
			System.out.println("Msg to console");
			driver.quit();
		}
		
		@Test(priority = 1)
		public void case2() {
			WebDriver driver=new ChromeDriver();
			Reporter.log("Msg to console",true);
			driver.quit();
		}
}
