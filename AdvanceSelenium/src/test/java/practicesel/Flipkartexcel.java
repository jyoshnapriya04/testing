package practicesel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row; 
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.latest.runtime.model.PropertyPreview.Type;

public class Flipkartexcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.flipkart.com/");
        WebElement search = driver.findElement(By.xpath("//input[@name='q']"));
        search.sendKeys("mobiles");
        search.sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        List<WebElement> names = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
        List<WebElement> prices = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
        System.out.println("Names count: " + names.size());
        System.out.println("Prices count: " + prices.size());

        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\OneDrive\\flipkartprices.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        Row row= sh.getRow(0);
        Cell c =row.getCell(1);
//        c.setCellType(CellType.STRING);
//        c.setCellValue("Moblie Name");
//        c.setCellValue("Moblie Price");
       // System.out.println(Math.min(names.size(), prices.size()));
        int rownum = 1;

        for (int i = 0; i < Math.min(names.size(), prices.size()); i++) {

            Row row1 = sh.createRow(rownum++);
            //System.out.println(rownum);

            row1.createCell(0).setCellValue(names.get(i).getText());
            row1.createCell(1).setCellValue(prices.get(i).getText());
        }

        FileOutputStream fos = new FileOutputStream("C:\\Users\\DELL\\OneDrive\\flipkartprices.xlsx");
        wb.write(fos);
        fos.close();
        wb.close();
        
        driver.quit();
        
        
	}
}
