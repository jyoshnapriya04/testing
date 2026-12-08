package pompage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class orgpage {

	@FindBy(name="accountname")
	private WebElement name;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	@FindBy(xpath="//input[@title='Cancel [Alt+X]']")
	private WebElement cancelbtn;

	public orgpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getName() {
		return name;
	}

	public WebElement getSavebtn() { 
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	
	public void getaccname(String orgname) {
		name.sendKeys(orgname);
		
	}
	

public void navigateToSave() {
		savebtn.click();
}
//	 

}
