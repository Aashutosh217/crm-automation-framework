package extra;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Demo3 {
	WebDriver driver;
	@Parameters("browser")
	@BeforeClass
		public void crossBrowser(String BROWSER) {
			//fetch the differnt browser from properties file
			if(BROWSER.equals("chrome")) {
				driver =new ChromeDriver();
			}
			else if(BROWSER.equals("edge")) {
				driver =new EdgeDriver();
			}
			else if(BROWSER.equals("firefox")) {
				driver =new FirefoxDriver();
			}
			else {
				driver =new ChromeDriver();
			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
	
		@Test
		public void case1() throws InterruptedException {
			System.out.println("Document is created successfully......");
			Thread.sleep(2000);
			driver.quit();
		}
		
}
