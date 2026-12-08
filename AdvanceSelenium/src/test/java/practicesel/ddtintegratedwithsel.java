package practicesel;

import java.io.FileInputStream;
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
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ddtintegratedwithsel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		//READ THE COMMON DATA FROM PROPERTY FILE
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties");
        Properties p = new Properties();
        p.load(fis);
        String BROWSER = p.getProperty("browser");
        String URL = p.getProperty("url");
        String USERNAME = p.getProperty("username");
        String PASSWORD= p.getProperty("password");
        fis.close();
        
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
        if(BROWSER.equals("chrome")) {
        	driver = new ChromeDriver();
        }else if(BROWSER.equals("Edge")) {
        	driver = new EdgeDriver();
        }else if(BROWSER.equals("FireFox")) {
            	driver = new FirefoxDriver();	
        	}else {
        		driver = new ChromeDriver();
        	}
     
        //login to app
        driver.manage().timeouts().getImplicitWaitTimeout();
        driver.get(p.getProperty("url"));
		driver.findElement(By.name("user_name")).sendKeys(p.getProperty("username"));
		driver.findElement(By.name("user_password")).sendKeys(p.getProperty("password"));
		driver.findElement(By.id("SubmitButton")).click();
		
		// Navigate to Organizations
		driver.findElement(By.linkText("Organizations")).click();

		// Wait for Create Organization button
		WebDriverWait wait = new WebDriverWait(
		    driver, Duration.ofSeconds(10));

		WebElement createOrg = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        By.xpath("//img[@title='Create Organization...']")
		    )
		);

		// Click Create Organization
		createOrg.click();
		
		
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
       
        
        
//     // Mouse hover on profile icon
//        WebElement ele = driver.findElement(
//            By.xpath("//img[@src='themes/softed/images/user.PNG']")
//        );
//
//        Actions act = new Actions(driver);
//
//        act.moveToElement(ele).perform();
//
//        Thread.sleep(2000);
//     // Handle alert if present
//        try {
//            Alert al = driver.switchTo().alert();
//
//            System.out.println(al.getText());
//
//            al.accept();
//
//        } catch (NoAlertPresentException e) {
//            System.out.println("No alert present");
//        }
//        // Click Sign Out
//        
//
//        driver.findElement(By.linkText("Sign Out")).click();
//        
        
     // Handle alert if present
//        try {
//            Alert al = driver.switchTo().alert();
//
//            System.out.println(al.getText());
//
//            al.accept();
//
//        } catch (NoAlertPresentException e) {
//            System.out.println("No alert present");
//        }

        // Logout
        WebElement ele = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']") );
        Actions act = new Actions(driver);
        act.moveToElement(ele).perform();
        Thread.sleep(2000);
//        WebElement profile = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
//        	Actions act1 = new Actions(driver);
//        	act1.moveToElement(profile).perform();
        	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        	WebElement signOut = wait1.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));
        	signOut.click();
           driver.quit();
	}
}
