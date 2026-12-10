package pompage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtitlites.ActionUtility;
import genericUtitlites.WebDriverUtilites;

public class Homepage {

	@FindBy(linkText="Organizations")
	private WebElement orglink;
	
	@FindBy(linkText="Contacts")
	private WebElement contactslink;
	
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement plus;

	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement flink ;
	
	@FindBy(linkText="Sign Out")
	private WebElement signout;
	
	public WebElement getFlink() {
		return flink; 
	}


	public WebElement getSignout() {
		return signout;
	}


	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	public WebElement getOrglink() {
		return orglink;
	}

	public WebElement getContactslink() {
		return contactslink;
	}

	public WebElement getPlus() {
		return plus;
	}
	
	public void logoutApp(WebDriver driver) {
		WebDriverUtilites util = new WebDriverUtilites();
		util.visibilityOfElementLocatedExWait("dvHeaderText");

		// 2. Locate and interact with the profile icon
		WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		ActionUtility act = new ActionUtility(driver);
		//act.ActionUtils(driver);
		act.mouseHoverElement(profile);
		act.clickElement(profile); // Note: You may notActionUtility need both hover and click depending on how the Vtiger menu
									// triggers

		// 3. Wait for and click Sign Out
		WebElement logout = driver.findElement(By.linkText("Sign Out"));
		util.elementToClickableExplicitWait(logout);
		act.clickElement(logout);
	}

	public void navigateToOrg() {
		orglink.click();

	}

	public void navigateToCon() {
		contactslink.click();
	}
	public void navigateToCreate() {
		plus.click();
	}
	
}
