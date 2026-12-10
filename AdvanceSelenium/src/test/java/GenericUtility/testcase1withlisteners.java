package GenericUtility;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test;

	import com.aventstack.extentreports.Status;

import genericUtitlites.ActionUtility;
import genericUtitlites.FileUtility;
import genericUtitlites.JavaUtility;
import genericUtitlites.UtilityClassObject;
import genericUtitlites.WebDriverUtilites;
import pompage.Homepage;
import pompage.Loginpage;
import pompage.orgpage;

	@Listeners(genericUtitlites.Listernersimplementation.class)
	public class testcase1withlisteners {
		@Test(retryAnalyzer= genericUtitlites.retryanalyzerImplementation.class)
	    public void CreateOrganisation()throws Throwable {

	        // Create Objects For Utilities
	        FileUtility fLib = new FileUtility();
	        JavaUtility jLib = new JavaUtility();
	        WebDriverUtilites wLib = new WebDriverUtilites();
	        ActionUtility aLib = new ActionUtility(null);
	        UtilityClassObject uco=new UtilityClassObject();
	        
	        String propertypath="C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties";
	        String excelpath="C:\\Users\\DELL\\OneDrive\\Desktop\\data\\excel.ord.xlsx";

	     // Read Data From Property File
	        String browser = fLib.getDataFromPropertyFile(propertypath, "browser");
	        String url = fLib.getDataFromPropertyFile(propertypath, "url");
	        String username = fLib.getDataFromPropertyFile(propertypath, "username");
	        String password = fLib.getDataFromPropertyFile(propertypath, "password");

	        // Generate Random Number
	        int randomInt = jLib.randomNumber();

	        // Read Test Data From Excel
	        String OrgName = fLib.getDataFromExcelFile(excelpath, "Sheet1", 1, 2) + randomInt;

	        // Launch Browser
	        wLib.launchTheBrowser(browser);

	        WebDriver driver = UtilityClassObject.getDriver();

	        // Navigate To Application
	        wLib.navigateToAppln(url);

	        // Login To Application Using Login POM
	        Loginpage lp = new Loginpage(driver);
	        lp.login(username, password);

	        // Navigate To Organization Using HomePage POM
	        Homepage hp = new Homepage(driver);
	        hp.navigateToOrg();

	        // Click On Create Organization
	        orgpage op = new orgpage(driver);
	        hp.navigateToCreate();

	        // Enter Organization Name
	        op.getaccname(OrgName);

	        // Click On Save
	        op.getSavebtn().click();
	        
	        
	        UtilityClassObject.getTest().log(Status.INFO, "inside the script");
	       

	        // Verify Organization Creation
	      //  wLib.visibilityOfElementLocatedExWait("dvHeaderText");

//	        String headerInfo = driver.findElement(
//	                By.xpath("//span[@class='dvHeaderText']")).getText();
	//
//	        if (headerIno.contains(OrgName)) {
//	            System.out.println(OrgName + " organisation created == PASS");
//	        } else {
//	            System.out.println(OrgName + " organisation is not created == FAIL");
//	        }

	        // Logout From Application Using HomePage POM
	     //   aLib.ActionUtils(driver);
	      //  aLib.mouseHoverElement(hp.getflink());
	//
	      //  WebElement signOut = hp.getsign();
	      //  wLib.elementToClickableExplicitWait(signOut);
	       // aLib.clickElement(signOut);
	        


	        // Close Browser
	        driver.quit();

	    }
	}

