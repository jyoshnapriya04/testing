package GenericUtility;

	import java.io.FileInputStream;
	import java.time.Duration;
	import java.util.Properties;
	import java.util.Random;

	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

import pompage.Loginpage;

	
	public class Testcase3 {
		public static void main(String[] args) throws Throwable {
			 FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties");
			  Properties pobj=new Properties();
			  pobj.load(fis);
//			  
			  String browser=pobj.getProperty("browser");
			  String url=pobj.getProperty("url");
			  String username=pobj.getProperty("username");
			  String password=pobj.getProperty("password");
			  
			  Random random=new Random();
			  int randomInt=random.nextInt(1000);
			  
			  FileInputStream fis1=new FileInputStream("C:\\Users\\DELL\\OneDrive\\Documents\\excel.ord.xlsx");
				Workbook wb=WorkbookFactory.create(fis1);
				Sheet sh=wb.getSheet("org");
				Row r=sh.getRow(1);
				Cell c=r.getCell(2);
				String OrgName=r.getCell(2).toString()+randomInt+"";
				String phone=r.getCell(5).toString();
			  //read test data from excel
			  WebDriver driver;
			  if(browser.equalsIgnoreCase("chrome"))
			  {
				 driver = new ChromeDriver(); 
			  }
			  else if(browser.equalsIgnoreCase("edge"))
			  {
				  driver = new EdgeDriver();
			  }
			  else if(browser.equalsIgnoreCase("firefox"))
			  {
				  driver = new FirefoxDriver();
			  }
			  else
			  {
				  driver = new ChromeDriver();
			  }
			 
			    //login to app
			 Loginpage lp= new Loginpage(driver);
			  driver.get(url);
			  lp.getLogin().sendKeys(username);
			  lp.getPassword().sendKeys(password);
			  lp.getLoginbtn().click();
				  
				  //navigate to the Organization
				  driver.findElement(By.linkText("Organizations")).click();
				  
				  //Click on Organization
				  driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
				  //enter the values
				  driver.findElement(By.name("accountname")).sendKeys(OrgName);
				  driver.findElement(By.id("phone")).sendKeys(phone);
				  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				  
				  
				  //logut the application
				
				  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				  
				  wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));
				  
				  String headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				  if(headerInfo.contains(OrgName)) {
					  System.out.println(OrgName+"organisation created==pass");
				  }
				  else {
					  System.out.println(OrgName+"organisation is not created==fail");
				  }
				  
				  WebElement ele = (driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
				  Actions act= new Actions(driver);
	            act.moveToElement(ele).perform();			  
				 
			
				   WebElement signOut=wait.until(ExpectedConditions.elementToBeClickable( By.linkText("Sign Out")));
				   signOut.click();
				  
				 //driver.findElement(By.linkText("Sign Out")).click();
				  driver.quit();			  
				 
				  
				  
			  
				  
				  
		}


	
}
