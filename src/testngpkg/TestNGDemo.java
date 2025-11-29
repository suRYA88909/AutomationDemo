package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {
	@BeforeTest
		public void setup() {
		System.out.println("Browser Opening");
			
		}
	@BeforeMethod
	public void urlLoading() {
		System.out.println("Open Url");
		
	}
	@Test(priority =2,invocationCount=3)
	public void test1() {
		System.out.println("Test 1");
		
	}
	@Test(priority =4,enabled=true)
	public void test2() {
		System.out.println("Test 2");
	}
	@Test(priority=1,groups="smoke")
	public void test3() {
		System.out.println("Test 3");
	}
	@Test(priority=3,dependsOnMethods="test2")
	public void test4() {
		System.out.println("Test 4");
	
	}
	@AfterMethod
	public void aftrmethod() {
		System.out.println("Closing url");
	}
	@AfterTest
	public void end() {
		System.out.println("Closing Browser");
		
		
	
		
	}
	
	}


