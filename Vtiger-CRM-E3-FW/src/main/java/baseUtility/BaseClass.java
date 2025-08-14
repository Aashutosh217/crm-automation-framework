package baseUtility;

import java.io.IOException;
import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.FileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class BaseClass {
	
	public WebDriver driver;
	public static WebDriver sdriver;
	@BeforeSuite
	public void repConfi() {
		//System.out.println("DataBase connectivity + Repot Configration");
	}
	
	@BeforeTest
	public void preCon() {
		System.out.println("Pre-Condition");

	}
	
	@BeforeClass
	public void openBro() {
		System.out.println("Please Press Choice to Browser Open");
		Scanner sc=new Scanner(System.in);
		System.out.println("Press 1=>For ChromeDriver");
		System.out.println("Press 2=>For EdgeDriver");
		System.out.println("Press 3=>For FirefoxDriver");
		int choice=sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("You have selected ChromeDriver");
				driver=new ChromeDriver();
				break;
		case 2:
			System.setProperty("webdriver.edge.driver", "C:\\Users\\DELL\\Downloads\\edgedriver_win64\\msedgedriver.exe");
			System.out.println("You have selected EdgeDriver");
				driver=new EdgeDriver();
				break;
		case 3:
			System.out.println("You have selected FirefoxDriver");
				driver=new FirefoxDriver();
				break;
			default:
			System.out.println("You have not selected any Browser");
			}
		sdriver=driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		sc.close();

	}
	
	@BeforeMethod
	public void login() throws IOException {
		//Create Object of File Utility Class
		FileUtility file=new FileUtility();
					
		//Access data from FileUtility class of getDataFromPropFile()
		String URL =file.getDataFromPropFile("url");
		String USERNAME =file.getDataFromPropFile("un");
		String PASSWORD =file.getDataFromPropFile("pwd");
		System.out.println("Login");
		driver.get(URL);
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginBtn().click();
	}
	
	@AfterMethod
	public void logout() {
		System.out.println("Logout");
		WebDriverUtility wdUtil=new WebDriverUtility(driver);
		HomePage hp=new HomePage(driver);
		WebElement profile=hp.getProfile();
		wdUtil.hover(profile);
		hp.getSignOut().click();

	}
	
	@AfterClass
	public void closeBro() {
		System.out.println("Browser close");
		driver.quit();
	}
	
	@AfterTest
	public void postCon() {
		System.out.println("Post Condition");

	}
	
	@AfterSuite
	public void repBackup() {
		//System.out.println("Close DataBase+Report Backup");
	}
	
}
