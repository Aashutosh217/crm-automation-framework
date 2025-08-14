package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocPage {
	//initialization
	public DocPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="img[alt='Create Document...']")
	private WebElement plusIcon;
	
	@FindBy(name="notes_title")
	private WebElement docTitle;
	
	@FindBy(css="input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(name="folderid")
	private WebElement folderName;
	
	@FindBy(name="filelocationtype")
	private WebElement downloadType;
	
	@FindBy(name="filestatus")
	private WebElement actCheckbox;
	
	@FindBy(id="fileversion")
	private WebElement fileVersion;

	public WebElement getPlusIcon() {
		return plusIcon;
	}

	public WebElement getDocTitle() {
		return docTitle;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getFolderName() {
		return folderName;
	}

	public WebElement getDownloadType() {
		return downloadType;
	}

	public WebElement getActCheckbox() {
		return actCheckbox;
	}

	public WebElement getFileVersion() {
		return fileVersion;
	}
}
