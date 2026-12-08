package practicesel;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.Browser;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class RealTimejsonexceution {

	@Test
	public void createOrgname(XmlTest test)throws EncryptedDocumentException, IOException, InterruptedException, ParseException {
	        JSONParser parser = new JSONParser();
        Object obj = parser.parse(new FileReader("C:\\Users\\DELL\\OneDrive\\Desktop\\data\\appcommondata.json"));
        JSONObject map = (JSONObject)obj;
        
        String Url = test.getParameter("url");
        String Browser = test.getParameter("browser");
        String username = test.getParameter("username");
        String password = test.getParameter("password");

//        String Browser = map.get("Browser").toString();
//        String Url =map.get("Url").toString();
//        String Username = map.get("Username").toString();
//        String Password=map.get("Password").toString();
//
//        
        Random random = new Random();
        int randomInt =random.nextInt(1000);
        
        //READ TEST SCRIPT FROM EXCEL FILE
        FileInputStream fis1 = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Documents\\excel.ord.xlsx"); 
		Workbook wb1 = WorkbookFactory.create(fis1);
		Sheet sh = wb1.getSheet("Sheet2");
		Row r = sh.getRow(1);
		Cell c = r.getCell(2);
        String orgName = r.getCell(1).toString()+ randomInt;
        wb1.close();
        
        WebDriver driver = null;
        if(Browser.equals("chrome")) {
        	driver = new ChromeDriver();
        }else if(Browser.equals("Edge")) {
        	driver = new EdgeDriver();
        }else if(Browser.equals("FireFox")) {
            	driver = new FirefoxDriver();	
        	}else {
        		driver = new ChromeDriver();
        	}
     
        //login to app
        driver.manage().timeouts().getImplicitWaitTimeout();
        driver.get(Url);
		driver.findElement(By.name("user_name")).sendKeys(username);;
		driver.findElement(By.name("user_password")).sendKeys((password));
		driver.findElement(By.id("SubmitButton")).click();
//		
		// Navigate to Organizations
		driver.findElement(By.linkText("Organizations")).click();

		// Wait for Create Organization button
		WebDriverWait wait = new WebDriverWait(
		    driver, Duration.ofSeconds(10));

		WebElement createOrg = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@title='Create Organization...']")));

		// Click Create Organization
		createOrg.click();
		
		
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
        
        WebElement ele = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']") );
        Actions act = new Actions(driver);
        act.moveToElement(ele).perform();
        Thread.sleep(2000);
        WebDriverWait wait1  = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement signOut = wait1.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));
        signOut.click();
        driver.quit();
	}

}
