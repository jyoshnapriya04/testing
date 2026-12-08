package TestNG.com;

import org.testng.annotations.Test;

public class DataProvider {

	@org.testng.annotations.DataProvider
	public Object[][] getData(){
		Object[][] obj = new Object[2][2];
		obj[0][0]="hii";	
		obj[0][1]="welcome";	
		obj[1][0]="hello";	
		obj[1][1]="happy"; 
		return obj;	

	}

	
	@Test(dataProvider = "getData")
	public void test(String username,String password)
	{
		System.out.println(username+" "+password);
	}



} 


