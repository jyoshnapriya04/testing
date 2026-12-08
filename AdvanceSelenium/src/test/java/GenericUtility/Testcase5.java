package GenericUtility;



	import java.io.FileInputStream;
	import java.time.Duration;
	import java.util.Properties;
	import java.util.Random;

	import org.apache.poi.ss.usermodel.*;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class Testcase5 {
		    public static void main(String[] args) throws Throwable {

		        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties");

		        Properties pobj = new Properties();
		        pobj.load(fis);

		        String browser = pobj.getProperty("browser");
		        String url = pobj.getProperty("url");
		        String username = pobj.getProperty("username");
		        String password = pobj.getProperty("password");

		        Random random = new Random();
		        int randomInt = random.nextInt(1000);

		        FileInputStream fis1 = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Documents\\excel.ord.xlsx");
		        Workbook wb = WorkbookFactory.create(fis1);
		        Sheet sh = wb.getSheet("org");
		        Row r = sh.getRow(1);
		        String OrgName=r.getCell(2).toString()+randomInt+"";
		        String Lname = r.getCell(6).toString()+randomInt+"";

		        // Read existing organization name from Excel
		        
		        WebDriver driver;

		        if (browser.equalsIgnoreCase("chrome")) {
		            driver = new ChromeDriver();
		        } else if (browser.equalsIgnoreCase("edge")) {
		            driver = new EdgeDriver();
		        } else if (browser.equalsIgnoreCase("firefox")) {
		            driver = new FirefoxDriver();
		        } else {
		            driver = new ChromeDriver();
		        }

		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		        // Login to application
		        driver.get(url);
		        driver.findElement(By.name("user_name")).sendKeys(username);
		        driver.findElement(By.name("user_password")).sendKeys(password);
		        driver.findElement(By.id("submitButton")).click();

		        // Navigate to Contacts
		        driver.findElement(By.linkText("Contacts")).click();

		        // Click on Create Contact
		        driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		        // Enter Last Name
		        driver.findElement(By.name("lastname")).sendKeys(Lname);

		        // Click on Organization lookup icon
		        driver.findElement(By.xpath("//img[@src='themes/softed/images/select.gif']")).click();

		        driver.findElement(By.xpath("//img[@title='Select']")).click();
				String actpopup=driver.getWindowHandle();
				driver.findElement(By.xpath("//body[@class='small']"));
				for (String handle : driver.getWindowHandles()) {
				    if (!handle.equals(actpopup)) {
				        driver.switchTo().window(handle);
				        break;
				    }
				}
				

				driver.findElement(By.linkText("Qspider194")).click();
				driver.switchTo().window(actpopup);
		        // Save Contact
		        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		        // Verify Contact Creation
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        wait.until(ExpectedConditions.visibilityOfElementLocated(
		                By.className("dvHeaderText")));

		        String headerInfo = driver.findElement(
		                By.xpath("//span[@class='dvHeaderText']")).getText();

		        if (headerInfo.contains(Lname)) {
		            System.out.println(Lname + " contact created successfully == PASS");
		        } else {
		            System.out.println(Lname + " contact is not created == FAIL");
		        }

		        // Logout application
		        WebElement ele = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		        Actions act = new Actions(driver);
		        act.moveToElement(ele).perform();

		        WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));

		        signOut.click();

		        driver.quit();

		       
		    }
		
}
