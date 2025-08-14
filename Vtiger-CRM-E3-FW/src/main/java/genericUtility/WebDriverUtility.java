																																																																																																																													package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	WebDriver driver;
	Actions act;
	
	public WebDriverUtility(WebDriver driver){
		this.driver=driver;
		this.act=new Actions(driver);
	}

	public void winMax() {
		driver.manage().window().maximize();
	}
	
	//===========Scrolling using javaScript method
	public void scrollIntoView(WebElement element) {
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("arguments[0]", element);
	}
	
	public void scrollByOffset(int x, int y) {
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(x,y)");
	}
	
	//=========TakeScreenshot============
	public void takeFullPageScreenshot() throws IOException {
		//Taking screenshot of a WebPage
		TakesScreenshot tks = (TakesScreenshot) driver;
		File source = tks.getScreenshotAs(OutputType.FILE);
		File destination = new File("D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\src\\test\\resources\\ss2.png");	
		FileHandler.copy(source, destination);
	}
	
	public void takeScreenshot(WebElement element) throws IOException {
		//Taking screenshot of a WebElement
		File source = element.getScreenshotAs(OutputType.FILE);
		File destination = new File("D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\src\\test\\resources\\ss3.png");	
		FileHandler.copy(source, destination);
	}
	
	//=========Mouse action==========
	public void hover(WebElement element) {
		act.moveToElement(element).build().perform();;
	}
	
	public void rightClick(WebElement element) {
		act.contextClick(element).build().perform();;
	}
	
	public void doubleClick(WebElement element) {
		act.doubleClick(element).build().perform();;
	}
	
	public void clickAndHold(WebElement element) {
		act.clickAndHold(element).build().perform();
	}
	
	public void dragAndDrop(WebElement source, WebElement target) {
		act.dragAndDrop(source, target).build().perform();
	}

	public void moveSliderByOffset(WebElement slider, int xOffset) {
		act.clickAndHold(slider).moveByOffset(xOffset, 0).release().perform();
	}

	//=========for implicit wait============
	public void implicitlyWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	//==========Select Class=============
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	public void select(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	public void select(String visibleText, WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(visibleText);
	}
	
	//=========Checkbox and Radio Button=========
	public void checkCheckbox(WebElement checkbox) {
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
	}

	public void uncheckCheckbox(WebElement checkbox) {
		if (checkbox.isSelected()) {
			checkbox.click();
		}
	}
	
	public boolean isCheckboxChecked(WebElement checkbox) {
		return checkbox.isSelected();
	}

	public void selectRadioButton(WebElement radioButton) {
		if (!radioButton.isSelected()) {
			radioButton.click();
		}
	}

	public boolean isRadioButtonSelected(WebElement radioButton) {
		return radioButton.isSelected();
	}
	
	// ===== Keyboard Shortcuts =====
	public void pressEnter(WebElement element) {
		element.sendKeys(Keys.ENTER);
	}

	public void pressEscape(WebElement element) {
		element.sendKeys(Keys.ESCAPE);
	}

	public void pressTab(WebElement element) {
		element.sendKeys(Keys.TAB);
	}

	public void pressCtrlA(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	}

	public void pressCtrlC(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "c"));
	}

	public void pressCtrlV(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
	}
	
	//=======Alert Handing=========
	public void acceptAlert() {
		driver.switchTo().alert().accept();
	}

	public void dismissAlert() {
		driver.switchTo().alert().dismiss();
	}

	public String getAlertText() {
		return driver.switchTo().alert().getText();
	}

	public void sendTextToAlert(String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	
	//==========Window Handling============
	public void switchToWindowByTitle(String partialWindowTitle) {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			driver.switchTo().window(handle);
			if (driver.getTitle().contains(partialWindowTitle)) {
				break;
			}
		}
	}

	public void switchToWindowByUrl(String partialUrl) {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			driver.switchTo().window(handle);
			if (driver.getCurrentUrl().contains(partialUrl)) {
				break;
			}
		}
	}

	public void switchToParentWindow(String parentWindowHandle) {
		driver.switchTo().window(parentWindowHandle);
	}

	public void closeAllChildWindows(String parentWindowHandle) {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			if (!handle.equals(parentWindowHandle)) {
				driver.switchTo().window(handle);
				driver.close();
			}
		}
		driver.switchTo().window(parentWindowHandle);
	}

}
