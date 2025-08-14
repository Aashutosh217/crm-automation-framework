package comcast.crm.doc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectDropdownWithDownload {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage ().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("http://49.249.28.218:8888/");
		
		//Logging into Vtiger crm application
		WebElement un = driver.findElement(By.name("user_name"));
		un. sendKeys("admin");
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd. sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		
		//click on Document link
		driver. findElement (By.linkText("Documents")).click();

		//click on plus icon
		driver.findElement(By.cssSelector("img[alt='Create Document...']")).click();
		
		//select download type 
		driver.findElement(By.name("filelocationtype")).click();
		driver.findElement(By.xpath("//option[text()='Internal ']")).click();
		
		 //logging out
        Actions act= new Actions(driver);
		WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		act.moveToElement(profile).build().perform();
		driver.findElement (By.linkText("Sign Out")).click(); 
	}
}
