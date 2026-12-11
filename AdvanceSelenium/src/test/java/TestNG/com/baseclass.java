package TestNG.com;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import genericUtitlites.DataBaseUtility;
import genericUtitlites.FileUtility;
import genericUtitlites.UtilityClassObject;
import genericUtitlites.WebDriverUtilites;
import pompage.Homepage;
import pompage.Loginpage;

public class baseclass {

	 public DataBaseUtility dlib = new DataBaseUtility();
	 public FileUtility fis=new FileUtility();
	 public WebDriverUtilites wblib=new WebDriverUtilites();
	 public WebDriver driver=null;
	 
	 
		@BeforeSuite
		public void configBS() throws Throwable {
		//	dlib.createToDatabase("jdbc:mysql://localhost:3306/mydb","root","root");
			System.out.println("===connected to database===");
		}
		
	//@Parameters("BROWSER")
	@BeforeClass
	public void configBC(@Optional String browser) throws Throwable {
		String path = "C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties";
		String BROWSER1=fis.getDataFromPropertyFile(path, "browser");
		String URL=fis.getDataFromPropertyFile(path, "url");
		driver=wblib.launchTheBrowser(BROWSER1);
		System.out.println("Driver before setting: " + driver);
		UtilityClassObject.setDriver(driver);
		System.out.println("Driver after setting: "   + UtilityClassObject.getDriver());
		System.out.println("===launched the browser===");
		wblib.maximizeTheWindow();
		wblib.navigateToAppln(URL);
	}

//	@BeforeMethod
//	public void configBM() {
//    //String username=  ;
//	  
//	}
	@BeforeMethod
	public void configBM() throws Throwable {
		String path = "C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties";
		String USERNAME=fis.getDataFromPropertyFile(path, "username");
		String PASSWORD=fis.getDataFromPropertyFile(path, "password");
		Loginpage lp=new Loginpage(driver);
	     lp.login(USERNAME, PASSWORD);
	} 
//	@AfterMethod
//	public void configAM() {
//		System.out.println("After Method");
//	}
	
	@AfterMethod
	public void configAM() {
 		Homepage hp=new Homepage(driver);
		hp.getSignout();
		System.out.println("====logged out====");
	}
	
//
//	@AfterClass
//	public void configAclass() {
//		System.out.println("After class");
//	}

	@AfterClass 
	public void configAclass() {
		wblib.quitWindow();
		System.out.println("====Browser closed====");
	}
	
//	@AfterSuite
//	public void configAS() {
//		System.out.println("After Suite");
//	}
	
//
//	@AfterSuite
//	public void configAS() throws Throwable {
//		dlib.closeConnection();
//	}
	@AfterSuite
	public void configAS() throws Throwable {
	    System.out.println("Suite execution completed");
	}
	
}
