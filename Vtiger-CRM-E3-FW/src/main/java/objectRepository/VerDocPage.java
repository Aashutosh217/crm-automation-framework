package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VerDocPage {
	//initialization
	public VerDocPage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="dtlview_Title")
	private WebElement actualTitle;

	@FindBy(id="dtlview_Version")
	private WebElement actualFileVersion;
	
	public WebElement getActualTitle() {
		return actualTitle;
	}

	public WebElement getActualFileVersion() {
		return actualFileVersion;
	}
	
}
