package advanceReports;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(listenersUtility.Listeners_Imp.class)
public class Facebook1 {
	public WebDriver driver;
	public static WebDriver sdriver;
	
	@Test
	public void adRep1() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		sdriver=driver;
		driver.get("https://www.instagram.com/");
		Assert.assertTrue(true);
	}
	
	@Test
	public void adRep2() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		sdriver=driver;
		driver.get("https://www.facebook.com/");
		Assert.assertTrue(false);
	}
	@AfterMethod
	public void closeBro() {
		driver.quit();
	}
}
