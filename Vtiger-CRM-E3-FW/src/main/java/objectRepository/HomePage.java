package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	//initialization
	public HomePage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText ="Calendar")
	private WebElement calender;
	
	@FindBy(linkText ="Organizations")
	private WebElement organizations;
	
	@FindBy(linkText ="Contacts")
	private WebElement contacts;
	
	@FindBy(linkText ="Opportunities")
	private WebElement opportunities;
	
	@FindBy(linkText ="Products")
	private WebElement products;
	
	@FindBy(linkText ="Documents")
	private WebElement documents;
	
	@FindBy(linkText ="Email")
	private WebElement email;
	
	@FindBy(linkText ="Trouble Tickets")
	private WebElement troubleTickets;
	
	@FindBy(linkText ="Dashboard")
	private WebElement dashboard;
	
	@FindBy(linkText ="Leads")
	private WebElement leads;
	
	@FindBy(xpath ="//a[text()='More']")
	private WebElement more;
	
	@FindBy(css="img[src='themes/softed/images/user.PNG']")
	private WebElement profile;
	
	@FindBy(linkText="Sign Out")
	private WebElement signOut;
	
	public WebElement getCalender() {
		return calender;
	}
	
	public WebElement getOrganizations() {
		return organizations;
	}
	
	public WebElement getContacts() {
		return contacts;
	}
	
	public WebElement getOpportunities() {
		return opportunities;
	}
	
	public WebElement getProducts() {
		return products;
	}
	
	public WebElement getDocuments() {
		return documents;
	}
	
	public WebElement getEmail() {
		return email;
	}
	
	public WebElement getTroubleTickets() {
		return troubleTickets;
	}
	
	public WebElement getDashboard() {
		return dashboard;
	}
	
	public WebElement getLeads() {
		return leads;
	}
	
	public WebElement getMore() {
		return more;
	}

	public WebElement getProfile() {
		return profile;
	}

	public WebElement getSignOut() {
		return signOut;
	}
}
