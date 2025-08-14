package extra;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateDocWithTitleTest {
public static void main(String[] args) throws IOException {
		
		//step 1:Get the java representation object of  the physical file
		FileInputStream fis= new FileInputStream("D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\src\\test\\resources\\commonData.properties");
		
		//step 2:By using Properties class ,call load() and load all keys
		Properties pObj=new Properties();
		pObj.load(fis);
		
		//By using getProperty(), fetch the value
		//String BROWSER =pObj.getProperty("bro");
		String URL =pObj.getProperty("url");
		String USERNAME =pObj.getProperty("un");
		String PASSWORD =pObj.getProperty("pwd");
		
		//Get the data from excel file
		FileInputStream fis1= new FileInputStream("D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\src\\test\\resources\\testScript.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("Sheet1");
		Row row=sh.getRow(1);
		Cell cell=row.getCell(0);
		
		//fetch the value
		String value=cell.getStringCellValue();
		System.out.println(value);
		
		//set the data into excel sheet
		Cell cell1=row.createCell(3);
		cell1.setCellValue("www.thales.com");
		
		//save
		FileOutputStream fos=new FileOutputStream("D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\src\\test\\resources\\testScript.xlsx");
		wb.write(fos);
		
		//switch case to fetch different browser
		Scanner sc=new Scanner(System.in);
		System.out.println("Press 1=>For ChromeDriver");
		System.out.println("Press 2=>For EdgeDriver");
		System.out.println("Press 3=>For FirefoxDriver");
		int operation=sc.nextInt();
		
		WebDriver driver=null;
		
		switch(operation) {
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
		
		//fetch the differnt browser from properties file
		/*WebDriver driver=null;
		if(BROWSER.equals("chrome"))
			driver =new ChromeDriver();
		else if(BROWSER.equals("edge"))
			driver =new EdgeDriver();
		else if(BROWSER.equals("firefox"))
			driver =new FirefoxDriver();
		else
			driver =new ChromeDriver();*/
		
		//manage the window
		driver.manage ().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(URL);
		
		//Logging into Vtiger crm application
		WebElement un = driver.findElement(By.name("user_name"));
		un. sendKeys(USERNAME);
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd. sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//click on Document link
		driver. findElement (By.linkText("Documents")).click();

		//click on plus icon
		driver.findElement(By.cssSelector("img[alt='Create Document...']")).click();

		//Enter the valid data into form
		WebElement docTitle=driver.findElement(By.name("notes_title"));
		String title=value;
		docTitle.sendKeys(title);
		
		//click on save button
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		
		//verification
		String actualTitle=driver.findElement(By.id("dtlview_Title")).getText();
		if(actualTitle.equals(title)) {
			System.out.println("Document title created successfully....");
		}
		
		//logging out
		Actions act= new Actions(driver);
		WebElement profile=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		act.moveToElement(profile).build().perform();
		driver. findElement (By.linkText("Sign Out")).click();
		
		sc.close();
		driver.quit();
	}
}