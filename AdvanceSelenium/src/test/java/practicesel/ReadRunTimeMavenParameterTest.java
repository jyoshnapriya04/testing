package practicesel;

import org.testng.annotations.Test;

public class ReadRunTimeMavenParameterTest {

         @Test
         public void runtimeparametertest() {
         System.out.println("testng test");
         String url = System.getProperty("url");
         String browser = System.getProperty("browser");
         String username = System.getProperty("username");
         String password = System.getProperty("password");
         
         System.out.println(url);
         System.out.println(browser);
         System.out.println(username);
         System.out.println(password);


         
}


}
