//package baseclassutility;
//
//import org.testng.annotations.Test;
//
//public class configAnnotation extends baseclass {
//
//	@Test
//	public void test() {
//		System.out.println("exceuted");
//		
//}
//
//	@Test
//	public void test1() {
//		System.out.println("exceuted again "); 
//		
//}
//}
package TestNG.com;


import org.testng.annotations.Test;

import genericUtitlites.ActionUtility;
import genericUtitlites.JavaUtility;
import pompage.Homepage;
import pompage.orgpage;

public class configAnnotation extends baseclass {

	
	@Test(groups="ST")
	public void WithOrgName() throws Throwable 
	{
		//navigate to organization
		Homepage hp=new Homepage(driver);
//		ActionUtility act=new ActionUtility(); 
//		act.ActionUtils(driver);
		//WebElement targetLink=ntf.getOrglink();
		//act.clickElement(ntf.getOrglink());
		Thread.sleep(3000);
		hp.getOrglink().click();
		
		//click on new organiztion
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String path="C:\\Users\\DELL\\OneDrive\\Desktop\\data\\excel.ord.xlsx";
		hp.getPlus().click();
		String orgname=fis.getDataFromExcelFile(path, "sheet1", 1, 2)+randomint+"";
		orgpage orgpage=new orgpage(driver);
		//act.clickElement(orgpage.getName());
		orgpage.getaccname(orgname);
			
		//act.clickElement(orgpage.getSavebtn());
	}

}
