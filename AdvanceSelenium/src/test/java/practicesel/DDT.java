package practicesel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DDT {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Documents\\commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		System.out.println(pobj.getProperty("url"));
		System.out.println(pobj.getProperty("username"));
		System.out.println(pobj.getProperty("password"));
		
		WebDriver driver= new FirefoxDriver();
		driver.get(pobj.getProperty("url"));
		driver.findElement(By.name("user_name")).sendKeys(pobj.getProperty("username"));
		driver.findElement(By.name("user_password")).sendKeys(pobj.getProperty("password"));
		driver.findElement(By.id("SubmitButton")).click();
		
		//driver.findElement(By.linkText(""))
		fis.close();
	}

}
