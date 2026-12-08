package practicesel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class dataexcelbacktoexcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Documents\\excel.ord.xlsx");
         Workbook wb = WorkbookFactory.create(fis);
         Sheet sh = wb.getSheet("sheet1");
         Row row = sh.getRow(4);
         Cell c =row.createCell(4);
         c.setCellType(CellType.STRING);
         c.setCellValue("pass");
         
         //to writemode in excel
         FileOutputStream fos = new FileOutputStream("C:\\Users\\DELL\\OneDrive\\Documents\\excel.ord.xlsx");
         wb.write(fos);
         wb.close();
        System.out.println("====EXCECUTED====");
	}

}
