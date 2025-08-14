package twoDimensionArray;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.FileUtility;

public class DataProviderAnotationTest {
	@DataProvider(name="accessData")
	public Object[][] accessData() throws EncryptedDocumentException, IOException {
	String fileName="D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\src\\test\\resources\\testData.xlsx";
	Object[][] data=accessDataFromExcel(fileName,"Sheet1");
	//AnimalTest an=new AnimalTest();
	return data;
	}
	
	public Object[][] accessDataFromExcel(String fileName,String sheetName) throws EncryptedDocumentException, IOException{
		Object[][] data=null;
		FileInputStream fis1= new FileInputStream(fileName);
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet(sheetName);
		int tolRow=sh.getLastRowNum()+1;
		int tolCell= sh.getRow(0).getLastCellNum();
		
		data=new String[tolRow][tolCell];
		
		for(int currentRow=1;currentRow<tolRow;currentRow++) {
			for(int currentCell=0;currentCell<tolCell;currentCell++) {
				data[currentRow][currentCell]=sh.getRow(currentRow).getCell(currentCell).getStringCellValue();
			}
		}
	return data;
	}
	
	@Test(dataProvider = "accessData")
	public void loginToFBTest(String user, String password) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys(user);
		driver.findElement(By.id("pass")).sendKeys(password);
		
		driver.findElement(By.name("login")).click();
		
		Thread.sleep(2000);
		
		driver.quit();
		
	}
	
	/*@DataProvider
	public Object[][] employeeTest() {
		Object[][] employees = new Object[5][2];
		employees[0][0]="Mohan";
		employees[0][1]="Kumar";
		
		employees[1][0]="Sohan";
		employees[1][1]="Kumar";
		
		employees[2][0]="Rohan";
		employees[2][1]="Kumar";
		
		employees[3][0]="Amar";
		employees[3][1]="Kumar";
		
		employees[4][0]="Badal";
		employees[4][1]="Kumar";
		
		return employees;
	}*/
}
