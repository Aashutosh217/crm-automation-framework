package extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2 {
	@Test
	public void create() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Reporter.log("Create Noida",true);
		driver.quit();
	}
	
	@Test(dependsOnMethods = "create")
	public void modify() {
		Reporter.log("Modify to NanaRao",true);
	}
	
	@Test(dependsOnMethods = "modify")
	public void delete() {
		Reporter.log("Delete Noida",true);
	}
}
