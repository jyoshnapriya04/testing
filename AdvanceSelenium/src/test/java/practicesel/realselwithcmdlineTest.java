package practicesel;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.Test;

public class realselwithcmdlineTest {

    @Test
    public void Cmdline() throws Throwable {

        // Read data from properties file
        FileInputStream fis = new FileInputStream(
            "C:\\Users\\DELL\\OneDrive\\Desktop\\data\\commondata.properties");

        Properties p = new Properties();
        p.load(fis);

        String BROWSER = p.getProperty("browser");
        String URL = p.getProperty("url");
        String USERNAME = p.getProperty("username");
        String PASSWORD = p.getProperty("password");

        fis.close();

        // Generate random number
        Random random = new Random();
        int randomInt = random.nextInt(1000);

        // Read data from Excel
        FileInputStream fis1 = new FileInputStream(
            "C:\\Users\\DELL\\OneDrive\\Documents\\excel.ord.xlsx");

        Workbook wb1 = WorkbookFactory.create(fis1);
        Sheet sh = wb1.getSheet("Sheet2");
        Row r = sh.getRow(1);

        String orgName = r.getCell(1).toString() + randomInt;

        wb1.close();
        fis1.close();

        // Launch browser
        WebDriver driver;

        if ("chrome".equalsIgnoreCase(BROWSER)) {
            driver = new ChromeDriver();
        } else if ("edge".equalsIgnoreCase(BROWSER)) {
            driver = new EdgeDriver();
        } else if ("firefox".equalsIgnoreCase(BROWSER)) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }

        try {

            // Maximize browser
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

            // Navigate to application
            driver.get(URL);

            // Login to application
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("user_name"))).sendKeys(USERNAME);

            driver.findElement(By.name("user_password"))
                  .sendKeys(PASSWORD);

            driver.findElement(By.id("SubmitButton")).click();

            // Navigate to Organizations
            wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Organizations"))).click();

            System.out.println("Login successful");

            // Click Create Organization
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//img[@title='Create Organization...']")))
                .click();

            // Enter organization name
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("accountname"))).sendKeys(orgName);

            // Save organization
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@title='Save [Alt+S]']")))
                .click();

            System.out.println("Save button clicked");

            // Wait for user icon
            By userIcon = By.xpath(
                "//img[contains(@src,'user.PNG')]");

            WebElement ele = wait.until(
                ExpectedConditions.visibilityOfElementLocated(userIcon));

            // Perform mouse hover
            Actions act = new Actions(driver);

            act.moveToElement(ele)
               .pause(Duration.ofSeconds(2))
               .perform();

            System.out.println("Mouse hover performed");

            // Sign Out locator
            By signOutLocator = By.xpath(
                "//a[normalize-space()='Sign Out']");

            // Check whether Sign Out becomes visible
            WebElement signOut;

            try {

                WebDriverWait shortWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

                signOut = shortWait.until(
                    ExpectedConditions.elementToBeClickable(
                        signOutLocator));

            } catch (TimeoutException e) {

                System.out.println("Hover did not open the menu");
                System.out.println("Trying to click the user icon");

                // Try clicking the user icon
                wait.until(ExpectedConditions.elementToBeClickable(
                    userIcon)).click();

                signOut = wait.until(
                    ExpectedConditions.elementToBeClickable(
                        signOutLocator));
            }

            // Click Sign Out
            signOut.click();

            // Verify logout
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("user_name")));

            System.out.println("Sign Out successful");

        } finally {

            // Close browser even if the test fails
            driver.quit();
        }
    }
}
    
    