package pompage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactspage {
	
   @FindBy(name="lastname")
   private WebElement lastname;
	

   @FindBy(name="mobile")
   private WebElement mobile;
   
   @FindBy(id="jscal_field_support_start_date")
   private WebElement startdate;
   
   
   @FindBy(id="jscal_field_support_end_date")
   private WebElement enddate;


   public contactspage(WebDriver driver) {
	PageFactory.initElements( driver,this);
   }


   public WebElement getLastname() {
	return lastname;
   }


   public WebElement getMobile() {
	return mobile;
   }


   public WebElement getStartdate() {
	return startdate;
   }


   public WebElement getEnddate() {
	return enddate;
   }
   
   
	
   
	
}
