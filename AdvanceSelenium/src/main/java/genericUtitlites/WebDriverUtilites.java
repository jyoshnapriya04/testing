package genericUtitlites;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtilites {

	public WebDriver driver=null;
	UtilityClassObject uco = new UtilityClassObject();
       
	
	//launch the browser222
	public WebDriver launchTheBrowser(String browser) {
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
			
		}
		else if(driver.equals("edge")) {
			driver=new EdgeDriver();
		
		}
		else if(driver.equals("FireFox")) {
			driver=new FirefoxDriver();
		}
		else
		{
			driver=new ChromeDriver();
			
		}
		uco.setDriver(driver);
		return uco.getDriver();
	}
	
		// maximize the window
		public void maximizeTheWindow() {
			 uco.getDriver().manage().window().maximize();
		}
		
		// Navigate to an appln
		public void navigateToAppln(String url) {
			uco.getDriver().get(url);
		}
		
		// fetch the title
		public String fetchTheTitle() {
			String title = uco.getDriver().getTitle();
			return title;
		}
		
		//fetch the current url
		public String getCurrentUrl()
		{
			String url=uco.getDriver().getCurrentUrl();
			return url;
		}
		
		//fetch the pagesource
		public String getPageSource()
		{
			String page=uco.getDriver().getPageSource();
			return page;
		}
		
		// maximize the window
		public void minimizeTheWindow() {
			uco.getDriver().manage().window().minimize();;
		}
		
		// maximize the window
		public void fullscreenTheWindow() {
			uco.getDriver().manage().window().fullscreen();
		}
		
		//fetch the window size by using getsize 
		public Dimension getSizeOfTheWindow()
		{
			return uco.getDriver().manage().window().getSize();
		}
		
		//fecth the postions of wndow by using getPosition
		public Point getpositionOfTheWindow()
		{
			return uco.getDriver().manage().window().getPosition();
		}
		
		//navigate to back page
		public void navigate_back()
		{
			uco.getDriver().navigate().back();
		}
		
		//navigate to forward page
		public void navigate_forward() {
			uco.getDriver().navigate().forward();
		}
		
		
		//navigate to web page and refersh
		public void navigate_refresh()
		{
			uco.getDriver().navigate().refresh();
		}

		//navigate to url using to("url") method
		public void navigate_to(String url)
		{
			uco.getDriver().navigate().to(url);
		}
		
		//navigate to new url web page
		public void navigate_ToStringUrl(String url) throws MalformedURLException
		{
			uco.getDriver().navigate().to(new URL(url));
		}
		
		//fetch single window
		public String fetchWindowID()
		{
			String wid=uco.getDriver().getWindowHandle();
			return wid;
		}
				
		//fetch the multiple windows by Url of the WebPage
		public void fetchMultipleWindowByUrl(String paritialWindow)
		{
			Set<String> windows=uco.getDriver().getWindowHandles();
			for (String winds : windows) {
				uco.getDriver().switchTo().window(winds);
				if(uco.getDriver().getCurrentUrl().contains(paritialWindow)) {
					uco.getDriver().switchTo().window(paritialWindow);
					break;
				}
			}
			
		}
		
		//fetch the multiple windows by Title of the WebPage
		public void fetchMultipleWindowByTitle(String paritialWindow)
		{
			Set<String> windows=uco.getDriver().getWindowHandles();
			for (String winds : windows) {
				uco.getDriver().switchTo().window(winds);
				if(uco.getDriver().getTitle().contains(paritialWindow)) {
					uco.getDriver().switchTo().window(paritialWindow);
					break;
				}
			}
					
		}
				
		//switchto navigate to multple windows
		public void switchToWindows(String wid)
		{
			uco.getDriver().switchTo().window(wid);
		}
		
		//set the window size
		public void setWindowSize(int width,int height)
		{
			uco.getDriver().manage().window().setSize(new Dimension(width, height));;
			
		}
		
		public void setPosition(int x,int y)
		{
			uco.getDriver().manage().window().setPosition(new Point(x, y));
		}
		
		//Implicit wait
		public void implicitWait() {
			uco.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
		
		//Explicit Wait for Element ToBeClickable
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		public void elementToClickableExplicitWait(WebElement element) {
			
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		
		//Explicit Wait for visibilityOfElementLocated
		public void visibilityOfElementLocatedExWait(String path) {
			wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath(path))));
		}
		
		//close the window
		public void closeWindow()
		{
			uco.getDriver().close();
		}
		
		//quit the window
		public void quitWindow()
		{
			uco.getDriver().quit();
		}


}