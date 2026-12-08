package practicesel;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class xml {

	@Test
	public void sampletest(XmlTest test) {
//		String URL= test.getParameter(("url"));
//		String BROWSER = test.getParameter(("browser"));
//		String USERNAME = test.getParameter(("username"));
//		String PASSWORD = test.getParameter(("password"));
 
		System.out.println(test.getParameter(("url")));
		System.out.println(test.getParameter(("browser")));
		System.out.println(test.getParameter(("username")));
		System.out.println(test.getParameter(("password")));

	}
}