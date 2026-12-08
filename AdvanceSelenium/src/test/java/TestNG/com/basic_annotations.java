package TestNG.com;

import org.testng.annotations.Test;

public class basic_annotations{

	
@Test(priority=4,dependsOnMethods="Test",groups="ST")
public void test(){
	System.out.println("test1 is passed");
}

@Test(priority=3)
public void Test(){
	System.out.println("test2 is passed");
}


@Test(priority =0,groups="RT")
public void test4(){
	System.out.println("test4 is passed");
}

@Test(priority =0,invocationCount=4,groups="ST")
public void test2(){
	System.out.println("yoooo");
}

@Test(priority =0,invocationCount=2,threadPoolSize=5,groups="RT")
public void Test2(){
	System.out.println("wasssuppppp");
}


}

