package extra;

import java.io.IOException;



import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseUtility.BaseClass;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import objectRepository.DocPage;
import objectRepository.HomePage;
import objectRepository.VerDocPage;

@Listeners(listenersUtility.Listeners_Imp.class)
public class CreateDocWithTitleTest2 extends BaseClass{
	@Test
	public void docPage() throws IOException {
		//Create Object of File Utility Class
		FileUtility file=new FileUtility();
			
		//Access data from FileUtility class of getDataFromExcelFile()
		String value=file.getDataFromExcelFile("Sheet1", 1, 0);
		String fileVr=file.getDataFromExcelFile("Sheet1", 1, 4);
			
		//click on Document link
		HomePage hp=new HomePage(driver);
		hp.getDocuments().click();

		//click on plus icon
		DocPage dp=new DocPage(driver);
		dp.getPlusIcon().click();
			
			
		//Enter the valid data into form
		String title=value+JavaUtility.genRanNum();
		dp.getDocTitle().sendKeys(title);
		
		//click on select folder component
		WebDriverUtility wdUtil=new WebDriverUtility(driver);
		WebElement folderName=dp.getFolderName();
        wdUtil.select(folderName,8);
        
	    //select download type 
	    WebElement  downloadType=dp.getDownloadType();
	    wdUtil.select("Internal", downloadType);
		
	    //active checkbox
	    WebElement actCheckBox=dp.getActCheckbox();
	    if(actCheckBox.isSelected()) {
	    	wdUtil.uncheckCheckbox(actCheckBox);
	    }
	    else {
	    	wdUtil.checkCheckbox(actCheckBox);
	    }
	    
	    //version name
	    String fileVersion=fileVr;
	    dp.getFileVersion().sendKeys(fileVersion);
	  
		//click on save button
		dp.getSaveBtn().click();
			
		//verification
		VerDocPage vdp=new VerDocPage(driver);
		
		String actualTitle=vdp.getActualTitle().getText();
		Assert.assertEquals(actualTitle, title);
		
		String actualFileVersion=vdp.getActualFileVersion().getText();
		Assert.assertEquals(actualFileVersion, fileVersion);
		/*if(actualTitle.equals(title)) {
			System.out.println("Document title created successfully....");
			Reporter.log("Document Title Created Successfully....");
		}
		
		String actualFileVersion=vdp.getActualFileVersion().getText();
		if(actualFileVersion.equals(fileVersion)) {
			System.out.println("File Version Created Successfully....");
			Reporter.log("File Version Created Successfully....");
		}*/
	}

}
