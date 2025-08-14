package comcast.crm.doc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SelectDropdownWithFolderName {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); 
		
		driver.get("http://49.249.28.218:8888/");
		
		//logging into Vtiger crm application
		driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.id("submitButton")).click();

       //click on document link
        driver.findElement(By.linkText("Documents")).click();

        //click on plus icon
        driver.findElement(By.xpath("//img[@title='Create Document...']")).click();

        //click on select folder component
        driver.findElement(By.name("folderid")).click();
        driver.findElement(By.xpath("//option[text()='sales folder ']")).click();
        
        //logging out
        Actions act= new Actions(driver);
		WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		act.moveToElement(profile).build().perform();
		driver.findElement (By.linkText("Sign Out")).click(); 
        
        driver.quit();
	}
}
